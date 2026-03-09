import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class BookingService {

    private RoomInventory inventory;
    private HashMap<String, Set<String>> allocatedRooms;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
        allocatedRooms = new HashMap<>();
    }

    public void processBookings(BookingQueue queue) {

        System.out.println("\nProcessing Bookings...\n");

        while (queue.hasRequests()) {

            Reservation reservation = queue.getNextRequest();

            String roomType = reservation.getRoomType();

            int available = inventory.getAvailability(roomType);

            if (available > 0) {

                String roomId = generateRoomId();

                allocatedRooms.putIfAbsent(roomType, new HashSet<>());
                allocatedRooms.get(roomType).add(roomId);

                inventory.updateAvailability(roomType);

                System.out.println("Booking Confirmed");
                System.out.println("Guest: " + reservation.getGuestName());
                System.out.println("Room Type: " + roomType);
                System.out.println("Room ID: " + roomId);
                System.out.println("-------------------------");

            } else {

                System.out.println("No rooms available for " + reservation.getGuestName());
            }
        }
    }

    private String generateRoomId() {
        return UUID.randomUUID().toString().substring(0,6);
    }

}