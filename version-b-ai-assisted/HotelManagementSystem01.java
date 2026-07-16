import java.util.Scanner;

public class HotelManagementSystem01 {

    static class Room {
        int roomNumber;
        boolean occupied;
        String guestName;

        Room(int roomNumber) {
            this.roomNumber = roomNumber;
            this.occupied = false;
            this.guestName = "";
        }
    }

    static Room[] rooms = {
            new Room(101),
            new Room(102),
            new Room(103),
            new Room(104),
            new Room(105)
    };

    public static Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public static void checkIn(int roomNumber, String guestName) {
        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }

        if (room.occupied) {
            System.out.println("Room " + roomNumber + " is already occupied.");
        } else {
            room.occupied = true;
            room.guestName = guestName;
            System.out.println("Guest " + guestName +
                    " checked into room " + roomNumber + ".");
        }
    }

    public static void checkOut(int roomNumber) {
        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return;
        }

        if (!room.occupied) {
            System.out.println("Room " + roomNumber + " is already vacant.");
        } else {
            System.out.println("Guest " + room.guestName +
                    " checked out from room " + roomNumber + ".");
            room.occupied = false;
            room.guestName = "";
        }
    }

    public static void viewAvailableRooms() {
        System.out.println("\nAvailable Rooms:");

        boolean found = false;

        for (Room room : rooms) {
            if (!room.occupied) {
                System.out.println("Room " + room.roomNumber);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Hotel Management System ---");
            System.out.println("1. Check-in");
            System.out.println("2. Check-out");
            System.out.println("3. View available rooms");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter room number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter guest name: ");
                    String guestName = sc.nextLine();

                    checkIn(roomNumber, guestName);
                    break;

                case 2:
                    System.out.print("Enter room number: ");
                    roomNumber = sc.nextInt();

                    checkOut(roomNumber);
                    break;

                case 3:
                    viewAvailableRooms();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}