import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Room {
    private int roomNumber;
    private boolean isAvailable;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.isAvailable = true; // Rooms are available by default
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void bookRoom() {
        isAvailable = false;
    }

    public void releaseRoom() {
        isAvailable = true;
    }
}

class Guest {
    private String name;
    private int roomNumber;

    public Guest(String name, int roomNumber) {
        this.name = name;
        this.roomNumber = roomNumber;
    }

    public String getName() {
        return name;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}

class Hotel {
    private List<Room> rooms;
    private List<Guest> guests;

    public Hotel(int numberOfRooms) {
        rooms = new ArrayList<>();
        guests = new ArrayList<>();
        for (int i = 1; i <= numberOfRooms; i++) {
            rooms.add(new Room(i));
        }
    }

    public void bookRoom(String guestName) {
        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.bookRoom();
                guests.add(new Guest(guestName, room.getRoomNumber()));
                System.out.println("Room " + room.getRoomNumber() + " has been booked for " + guestName);
                return;
            }
        }
        System.out.println("No rooms available.");
    }

    public void releaseRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                room.releaseRoom();
                guests.removeIf(guest -> guest.getRoomNumber() == roomNumber);
                System.out.println("Room " + roomNumber + " has been released.");
                return;
            }
        }
        System.out.println("Room " + roomNumber + " not found.");
    }

    public void displayAvailableRooms() {
        System.out.println("Available Rooms:");
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println("Room " + room.getRoomNumber());
            }
        }
    }
}

public class HotelManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel(5); // Create a hotel with 5 rooms

        while (true) {
            System.out.println("\n1. Book Room");
            System.out.println("2. Release Room");
            System.out.println("3. Display Available Rooms");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter guest name: ");
                    String guestName = scanner.nextLine();
                    hotel.bookRoom(guestName);
                    break;
                case 2:
                    System.out.print("Enter room number to release: ");
                    int roomNumber = scanner.nextInt();
                    hotel.releaseRoom(roomNumber);
                    break;
                case 3:
                    hotel.displayAvailableRooms();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}