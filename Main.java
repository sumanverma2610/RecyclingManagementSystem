package RecyclingManagementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RecyclingSystem system = new RecyclingSystem();
        system.loadData();

        while (true) {
            System.out.println("\n1.Register Household");
            System.out.println("2.Log Recycling Event");
            System.out.println("3.View Households");
            System.out.println("4.View Events");
            System.out.println("5.Generate Reports");
            System.out.println("6.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        String id = sc.nextLine();
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Address: ");
                        String address = sc.nextLine();
                        system.registerHousehold(id, name, address);
                        break;

                    case 2:
                        System.out.print("Household ID: ");
                        String hid = sc.nextLine();
                        System.out.print("Material: ");
                        String material = sc.nextLine();
                        System.out.print("Weight: ");
                        double weight = sc.nextDouble();
                        system.logEvent(hid, material, weight);
                        break;

                    case 3:
                        system.displayHouseholds();
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        system.displayEvents(sc.nextLine());
                        break;

                    case 5:
                        system.generateReports();
                        break;

                    case 6:
                        system.saveData();
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
