import java.util.HashMap;
import java.util.Map;

public class RoomInventory {

    private HashMap<String, Integer> rooms;

    public RoomInventory() {

        rooms = new HashMap<>();

        rooms.put("Single", 5);
        rooms.put("Double", 3);
        rooms.put("Suite", 2);
    }

    public void displayInventory() {

        System.out.println("Current Room Inventory:");

        for (Map.Entry<String, Integer> entry : rooms.entrySet()) {
            System.out.println(entry.getKey() + " Rooms Available: " + entry.getValue());
        }
    }

    public void updateRoom(String type, int count) {
        rooms.put(type, count);
    }

    public int getAvailability(String type) {
        return rooms.getOrDefault(type, 0);
    }

public void searchAvailableRooms() {
    System.out.println("Available Rooms:");

    for (String type : rooms.keySet()) {
        int count = rooms.get(type);

        if (count > 0) {
            System.out.println(type + " Rooms Available: " + count);
           }
        }
    }
}