package com.pluralsight;

import java.io.Console;

public class Main {

    private  static Main[] inventory = new Main[20];
    public static int quantityOfVehicle = 0;

    public static void main(String[] args) {

        // Initialize inventory with sample vehicles
        inventory[0] = new Vehicle (101121, "Ford Explorer", "Red", 45000, 13500);
        inventory[1] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000);
        inventory[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        inventory[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        inventory[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        inventory[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);
        inventory[6] = new Vehicle(101127, "Nissan Altima", "Gray", 82000, 6800);
        inventory[7] = new Vehicle(101128, "Hyundai Sonata", "Silver", 40000, 12500);
        inventory[8] = new Vehicle(101129, "Kia Sportage", "White", 35000, 14900);
        inventory[9] = new Vehicle(201121, "Ford Explorer", "Blue", 4000, 30500);
        inventory[10] = new Vehicle(291107, "Ford F150", "Black", 6500, 45500);
        quantityOfVehicle = 11;

        int command;

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("  1 - List all vehicles");
            System.out.println("  2 - Search by make/model");
            System.out.println("  3 - Search by price range");
            System.out.println("  4 - Search by color");
            System.out.println("  5 - Add a vehicle");
            System.out.println("  6 - Quit");

            command = Console.promptForInt("Enter your command: ");

            switch (command) {
                case 1:
                    listAllVehicles();
                    break;
                case 2:
                    findVehiclesByMakeModel();
                    break;
                case 3:
                    findVehiclesByPrice();
                    break;
                case 4:
                    findVehiclesByColor();
                    break;
                case 5:
                    addAVehicle();
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("INVALID COMMAND!! Please select a valid option.");
                    break;
            }
        }
    }

    private static void listAllVehicles() {
        System.out.println("\nListing all vehicles:");
        System.out.println("----------------------------------------");
        for (Vehicle v : inventory) {
            if (v == null) {
                continue;
            }
            displayVehicle(v);
        }
    }

    private static void findVehiclesByMakeModel() {
        String makeModelToSearchFor = ConsoleHelper.promptForString("Please enter a make/model to search for: ");

        System.out.println("\nVehicles matching '" + makeModelToSearchFor + "':");
        System.out.println("----------------------------------------");
        boolean found = false;

        for (Vehicle vehicle : inventory) {
            if (vehicle == null) {
                continue;
            }
            if (vehicle.getMakeModel().toLowerCase().contains(makeModelToSearchFor.toLowerCase())) {
                displayVehicle(vehicle);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles found matching that make/model.");
        }
    }

    private static void findVehiclesByPrice() {
        float minPrice = ConsoleHelper.promptForFloat("What's the minimum price? ");
        float maxPrice = ConsoleHelper.promptForFloat("What's the maximum price? ");

        System.out.println("\nVehicles in price range $" + minPrice + " - $" + maxPrice + ":");
        System.out.println("----------------------------------------");
        boolean found = false;

        for (Vehicle v : inventory) {
            if (v == null) {
                continue;
            }
            if (v.getVehiclePrice() >= minPrice && v.getVehiclePrice() <= maxPrice) {
                displayVehicle(v);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles found in that price range.");
        }
    }

    private static void findVehiclesByColor() {
        String colorToSearchFor = ConsoleHelper.promptForString("Please enter a color to search for: ");

        System.out.println("\nVehicles with color '" + colorToSearchFor + "':");
        System.out.println("----------------------------------------");
        boolean found = false;

        for (Vehicle v : inventory) {
            if (v == null) {
                continue;
            }
            if (v.getVehicleColor().equalsIgnoreCase(colorToSearchFor)) {
                displayVehicle(v);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No vehicles found with that color.");
        }
    }

    private static void addAVehicle() {
        if (quantityOfVehicle >= inventory.length) {
            System.out.println("Inventory is full! Cannot add more vehicles.");
            return;
        }

        long vehicleId = ConsoleHelper.promptForLong("What is the vehicle ID? ");
        String makeModel = ConsoleHelper.promptForString("Please enter the make/model: ");
        String color = ConsoleHelper.promptForString("Please enter the color: ");
        int odometerReading = ConsoleHelper.promptForInt("Please enter the mileage: ");
        float price = ConsoleHelper.promptForFloat("What is the cost of the vehicle? ");

        Vehicle newVehicle = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
        inventory[quantityOfVehicle] = newVehicle;
        quantityOfVehicle++;

        System.out.println("Vehicle added successfully!");
    }

    private static void displayVehicle(Vehicle v) {
        System.out.printf("ID: %d | %s %s | Mileage: %d | Price: $%.2f%n",
                v.getVehicleId(),
                v.getVehicleColor(),
                v.getMakeModel(),
                v.getOdometerReading(),
                v.getVehiclePrice());
    }
}
}
