public class SearchService {

    private RoomInventory inventory;

    public SearchService(RoomInventory inventory) {

        this.inventory = inventory;
    }

    public void showAvailableRooms(Room... rooms) {

        System.out.println("\nAvailable Rooms:");

        for (Room room : rooms) {

            int available = inventory.getAvailability(room.getType());

            if (available > 0) {

                room.displayDetails();
                System.out.println("Available: " + available);
            }
        }
    }
}