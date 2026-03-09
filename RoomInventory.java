import java.util.HashMap;

public class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void addRoomType(String type, int count) {

        inventory.put(type, count);
    }

    public int getAvailability(String type) {

        return inventory.getOrDefault(type, 0);
    }

    public void updateAvailability(String type) {

        int current = inventory.get(type);
        inventory.put(type, current - 1);
    }

    public void displayInventory() {

        for (String key : inventory.keySet()) {

            System.out.println(key + " Rooms Available: " + inventory.get(key));
        }
    }
}
