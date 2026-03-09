/**
 * Book My Stay Application
 * Hotel Booking Management System
 */

public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" Welcome to Book My Stay App ");
        System.out.println(" Hotel Booking System v1.0 ");
        System.out.println("=================================\n");

        // Create Room Objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Display Room Details
        single.displayDetails();
        doubleRoom.displayDetails();
        suite.displayDetails();

        // Initialize Inventory
        RoomInventory inventory = new RoomInventory();

        inventory.addRoomType("Single", 3);
        inventory.addRoomType("Double", 2);
        inventory.addRoomType("Suite", 1);

        System.out.println("\nCurrent Room Inventory:");
        inventory.displayInventory();

        // Search Service
        SearchService search = new SearchService(inventory);

        search.showAvailableRooms(single, doubleRoom, suite);

        // Booking Queue
        BookingQueue queue = new BookingQueue();

        queue.addRequest(new Reservation("Alice", "Single"));
        queue.addRequest(new Reservation("Bob", "Double"));
        queue.addRequest(new Reservation("Charlie", "Suite"));

        // Booking Service
        BookingService bookingService = new BookingService(inventory);

        bookingService.processBookings(queue);

        System.out.println("\nApplication Finished.");
    }
}