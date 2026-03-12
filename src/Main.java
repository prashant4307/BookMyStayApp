public class Main {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.displayInventory();

        System.out.println("\nUpdating Double rooms...");

        inventory.updateRoom("Double", 4);

        inventory.displayInventory();
    }
}