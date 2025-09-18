package ramos;

import java.util.ArrayDeque;
import java.util.Scanner;

public class WarehouseLoadingSystem {
    private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
    private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> storeItem();
                case 2 -> viewWarehouseStack();
                case 3 -> registerTruck();
                case 4 -> viewWaitingTrucks();
                case 5 -> loadNextTruck();
                case 0 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n=== Warehouse Loading System ===");
        System.out.println("[1] Store item (push)");
        System.out.println("[2] View warehouse stack");
        System.out.println("[3] Register arriving truck (enqueue)");
        System.out.println("[4] View waiting trucks");
        System.out.println("[5] Load next truck (pop item + poll truck)");
        System.out.println("[0] Exit");
        System.out.print("Choose an option: ");
    }

    private static void storeItem() {
        System.out.print("Enter item code: ");
        String code = scanner.nextLine();
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        Item newItem = new Item(code, name, quantity);
        warehouseStack.push(newItem);
        System.out.println("Item stored: " + newItem);
    }

    private static void viewWarehouseStack() {
        if (warehouseStack.isEmpty()) {
            System.out.println("Warehouse stack is empty.");
            return;
        }
        System.out.println("TOP →");
        for (Item item : warehouseStack) {
            System.out.println(item);
        }
        System.out.println("← BOTTOM");
    }

    private static void registerTruck() {
        System.out.print("Truck plate: ");
        String plate = scanner.nextLine();
        System.out.print("Driver name: ");
        String driver = scanner.nextLine();

        Truck newTruck = new Truck(plate, driver);
        truckQueue.offer(newTruck);
        System.out.println("Registered: " + newTruck);
    }

    private static void viewWaitingTrucks() {
        if (truckQueue.isEmpty()) {
            System.out.println("No trucks waiting.");
            return;
        }
        System.out.println("FRONT →");
        for (Truck truck : truckQueue) {
            System.out.println(truck);
        }
        System.out.println("← REAR");
    }

    private static void loadNextTruck() {
        if (warehouseStack.isEmpty()) {
            System.out.println("No items in warehouse to load.");
            return;
        }
        if (truckQueue.isEmpty()) {
            System.out.println("No trucks waiting to be loaded.");
            return;
        }

        Item item = warehouseStack.pop();
        Truck truck = truckQueue.poll();

        System.out.println("Loaded: " + item + " → " + truck);
        System.out.println("Remaining items in warehouse: " + warehouseStack.size());
        System.out.println("Remaining trucks waiting: " + truckQueue.size());
    }
}

class Item {
    private String code;
    private String name;
    private int quantity;

    public Item(String code, String name, int quantity) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("%-5s | %-18s | qty=%d", code, name, quantity);
    }
}

class Truck {
    private String plate;
    private String driver;

    public Truck(String plate, String driver) {
        this.plate = plate;
        this.driver = driver;
    }

    @Override
    public String toString() {
        return String.format("%s | %s", plate, driver);
    }
}
