package UC3;

package UC3;

public class InventoryApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.displayInventory();

        System.out.println("Updating availability...");

        inventory.updateAvailability("SingleRoom", 4);

        inventory.displayInventory();
    }
}