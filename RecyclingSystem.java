package RecyclingManagementSystem;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class RecyclingSystem {
    private HashMap<String, Household> households = new HashMap<>();
    private static final String FILE_NAME = "recycling_data.dat";

    // Load saved data
    public void loadData() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            households = (HashMap<String, Household>) ois.readObject();
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }

    // Save data
    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(households);
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    // Register Household
    public void registerHousehold(String id, String name, String address) {
        if (households.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate Household ID!");
        }
        Household h = new Household(id, name, address, LocalDate.now());
        households.put(id, h);
    }

    // Log Recycling Event
    public void logEvent(String id, String material, double weight) {
        if (weight < 0) throw new IllegalArgumentException("Weight cannot be negative!");

        Household h = households.get(id);
        if (h == null) throw new IllegalArgumentException("Household not found!");

        RecyclingEvent event = new RecyclingEvent(material, weight, LocalDate.now());
        h.addEvent(event);
    }

    // Display all households
    public void displayHouseholds() {
        households.values().forEach(System.out::println);
    }

    // Display events of one household
    public void displayEvents(String id) {
        Household h = households.get(id);
        if (h != null) {
            h.getEvents().forEach(System.out::println);
        }
    }

    // Reports
    public void generateReports() {
        Household top = null;
        double totalCommunityWeight = 0;

        for (Household h : households.values()) {
            totalCommunityWeight += h.getTotalWeight();
            if (top == null || h.getTotalPoints() > top.getTotalPoints()) {
                top = h;
            }
        }

        System.out.println("Top Household: " + (top != null ? top.getName() : "None"));
        System.out.println("Total Community Weight: " + totalCommunityWeight + " kg");
    }
}
