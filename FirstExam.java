package Kapooy;
import java.util.*;
import java.util.ArrayDeque;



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
        return String.format( code, name, quantity);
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
        return String.format(plate, driver);
    }
}


 class WareHouseLoadingSystem {
    private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
    private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Warehouse Loading System ===");
            System.out.println("[1] Store item (push)");
            System.out.println("[2] View warehouse stack");
            System.out.println("[3] Register arriving truck (enqueue)");
            System.out.println("[4] View waiting trucks");
            System.out.println("[5] Load next truck (pop item + poll truck)");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1 -> storeItem();
                case 2 -> viewWarehouseStack();
                case 3 -> registerTruck();
                case 4 -> viewWaitingTrucks();
                case 5 -> loadNextTruck();
                case 0 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private static void storeItem() {
        System.out.print("Item code: ");
        String code = scanner.nextLine();
        System.out.print("Item name: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline

        Item item = new Item(code, name, quantity);
        warehouseStack.push(item);
        System.out.println("Item stored: " + item);
    }

    private static void viewWarehouseStack() {
        System.out.println("\nTOP →");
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

        Truck truck = new Truck(plate, driver);
        truckQueue.offer(truck);
        System.out.println("Registered: " + truck);
    }

    private static void viewWaitingTrucks() {
        System.out.println("\nFRONT →");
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

public class FirstExam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

