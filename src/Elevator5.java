import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Elevator5 {
    public boolean doorOpen = false;
    public int currentFloor = 1;
    public final int TOP_FLOOR = 10;
    public final int MIN_FLOOR = 1;
    public int passengers = 0;
    public final int MIN_PASSENGERS = 1;
    public final int MAX_PASSENGERS = 10;
    Scanner scanner = new Scanner(System.in);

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

    public void addPassengers() {
        System.out.print("Enter number of passengers: ");
        passengers = scanner.nextInt();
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

    public void goToFloor(int desiredFloor) {
        System.out.println("\n--- Moving to floor " + desiredFloor + " ---");
        openDoor();
        closeDoor();

        while (currentFloor != desiredFloor) {
            if (currentFloor < desiredFloor) {
                goUp();
            } else {
                goDown();
            }
        }
        System.out.println("Arrived at floor " + currentFloor + "!");
        openDoor();
        closeDoor();
    }

    public void setFloor() {
        addPassengers();

        if (passengers < MIN_PASSENGERS) {
            System.out.println("Not enough passengers! Minimum " + MIN_PASSENGERS + " people required.");
        } else if (passengers > MAX_PASSENGERS) {
            System.out.println("Too many passengers! Maximum " + MAX_PASSENGERS + " people allowed.");
        } else {
            System.out.println("Passengers accepted: " + passengers);

            // Collect all floor requests
            ArrayList<Integer> floorRequests = new ArrayList<>();
            System.out.print("How many floors to visit? ");
            int numFloors = scanner.nextInt();

            for (int i = 1; i <= numFloors; i++) {
                System.out.print("Enter floor request " + i + ": ");
                int floor = scanner.nextInt();

                if (floor < MIN_FLOOR || floor > TOP_FLOOR) {
                    System.out.println("Invalid floor " + floor + "! Skipping.");
                } else {
                    floorRequests.add(floor);
                }
            }

            // Separate floors going up and going down from current floor
            ArrayList<Integer> goingUp = new ArrayList<>();
            ArrayList<Integer> goingDown = new ArrayList<>();

            for (int floor : floorRequests) {
                if (floor >= currentFloor) {
                    goingUp.add(floor);
                } else {
                    goingDown.add(floor);
                }
            }

            // Sort: up floors ascending, down floors descending
            Collections.sort(goingUp);
            Collections.sort(goingDown, Collections.reverseOrder());

            // Visit up floors first, then down floors
            System.out.println("\nFloor order (prioritized): " + goingUp + " then " + goingDown);

            for (int floor : goingUp) {
                goToFloor(floor);
            }
            for (int floor : goingDown) {
                goToFloor(floor);
            }

            System.out.println("\nAll floors visited! Back to standby.");
        }

        scanner.close();
    }
}