package RecyclingManagementSystem;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Household implements Serializable {
    private String id;
    private String name;
    private String address;
    private LocalDate joinDate;
    private int totalPoints;
    private double totalWeight;
    private List<RecyclingEvent> events;

    public Household(String id, String name, String address, LocalDate joinDate) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.joinDate = joinDate;
        this.totalPoints = 0;
        this.totalWeight = 0;
        this.events = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public LocalDate getJoinDate() { return joinDate; }
    public int getTotalPoints() { return totalPoints; }
    public double getTotalWeight() { return totalWeight; }
    public List<RecyclingEvent> getEvents() { return events; }

    public void addEvent(RecyclingEvent event) {
        events.add(event);
        totalPoints += event.getEcoPoints();
        totalWeight += event.getWeight();
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Address: " + address +
                ", Joined: " + joinDate + ", Points: " + totalPoints;
    }
}