import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    boolean booked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.booked = false;
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));

        while (true) {

            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nRoom Details");

                    for (Room room : rooms) {
                        System.out.println(
                                room.roomNumber + " | "
                                        + room.category + " | "
                                        + (room.booked ? "Booked" : "Available")
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();

                    boolean booked = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == roomNumber && !room.booked) {

                            room.booked = true;
                            booked = true;

                            System.out.println("Payment Successful");
                            System.out.println("Room Booked Successfully");
                        }
                    }

                    if (!booked) {
                        System.out.println("Room Not Available");
                    }

                    break;

                case 3:
                    System.out.print("Enter Room Number: ");
                    roomNumber = sc.nextInt();

                    boolean cancelled = false;

                    for (Room room : rooms) {

                        if (room.roomNumber == roomNumber && room.booked) {

                            room.booked = false;
                            cancelled = true;

                            System.out.println("Booking Cancelled Successfully");
                        }
                    }

                    if (!cancelled) {
                        System.out.println("No Active Booking Found");
                    }

                    break;

                case 4:
                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}