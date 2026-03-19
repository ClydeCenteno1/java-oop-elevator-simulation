public class Elevator {
    public boolean doorOpen = false; // Door is closed by default
    public int currentFloor = 1; // All elevator starts at the first floor
    public final int TOP_FLOOR = 10;
    public final int MIN_FLOOR = 1;

    public void openDoor() {
        System.out.print("\n Opening Door...");
        doorOpen = true;
        System.out.println("Door is open");
    }

    public void closeDoor() {
        System.out.print("\n Closing Door...");
        doorOpen = false;
        System.out.println("Door is closed");
    }

    public void goUp() {
        System.out.print("Going up one floor...");
        currentFloor++;
        System.out.println("Floor: " + currentFloor);
    }

    public void goDown() {
        System.out.print("Going down one floor...");
        currentFloor--;
        System.out.println("Floor: " + currentFloor);
    }
}