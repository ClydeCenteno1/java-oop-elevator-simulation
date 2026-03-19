

public class Elevator3 {
    public boolean doorOpen = false;
    public int currentFloor = 1;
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
        if (currentFloor == TOP_FLOOR) {
            System.out.println("Already at the top floor! Cannot go up.");
        } else if (doorOpen) {
            System.out.println("Please close the door first!");
        } else {
            System.out.print("Going up one floor...");
            currentFloor++;
            System.out.println("Floor: " + currentFloor);
        }
    }

    public void goDown() {
        if (currentFloor == MIN_FLOOR) {
            System.out.println("Already at the bottom floor! Cannot go down.");
        } else if (doorOpen) {
            System.out.println("Please close the door first!");
        } else {
            System.out.print("Going down one floor...");
            currentFloor--;
            System.out.println("Floor: " + currentFloor);
        }
    }

    public void setFloor() {
        int desiredFloor = 5;
        openDoor();
        closeDoor();

        while (currentFloor != desiredFloor) {
            if (currentFloor < desiredFloor) {
                goUp();
            } else {
                goDown();
            }
        }
    }
}