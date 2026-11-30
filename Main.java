import java.util.ArrayList;
import java.util.Scanner;

class Booking {
    int bookingId;
    String customerName;
    int seatNumber;
    String movieName;

    Booking(int bookingId, String customerName,
            int seatNumber, String movieName) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.seatNumber = seatNumber;
        this.movieName = movieName;
    }

    void display() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Movie: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("----------------------");
    }
}

public class Main {

    static ArrayList<Booking> bookings = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static int nextBookingId = 101;

    static String movieName = "Avengers";
    static int totalSeats = 10;
    static int ticketPrice = 150;

    static boolean isSeatBooked(int seatNumber) {

        for (Booking booking : bookings) {
            if (booking.seatNumber == seatNumber) {
                return true;
            }
        }

        return false;
    }

    static void showSeats() {

        System.out.println("\n--- SEAT STATUS ---");

        for (int i = 1; i <= totalSeats; i++) {

            if (isSeatBooked(i)) {
                System.out.println("Seat " + i + " : Booked");
            } else {
                System.out.println("Seat " + i + " : Available");
            }
        }
    }

    static void bookTicket() {

        System.out.print("\nEnter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter seat number (1-10): ");
        int seat = sc.nextInt();
        sc.nextLine();

        if (seat < 1 || seat > totalSeats) {
            System.out.println("Invalid seat number!");
            return;
        }

        if (isSeatBooked(seat)) {
            System.out.println("Seat already booked!");
            return;
        }

        Booking booking = new Booking(
            nextBookingId,
            name,
            seat,
            movieName
        );

        bookings.add(booking);

        System.out.println("\nTicket booked successfully!");
        System.out.println("Booking ID: " + nextBookingId);
        System.out.println("Ticket Price: Rs. " + ticketPrice);

        nextBookingId++;
    }

    static void showBookings() {

        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings available.");
            return;
        }

        System.out.println("\n--- ALL BOOKINGS ---");

        for (Booking booking : bookings) {
            booking.display();
        }
    }

    static void cancelTicket() {

        System.out.print("\nEnter booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Booking booking : bookings) {

            if (booking.bookingId == id) {
                bookings.remove(booking);

                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== MOVIE TICKET BOOKING =====");
            System.out.println("Movie: " + movieName);
            System.out.println("Ticket Price: Rs. " + ticketPrice);

            System.out.println("\n1. Show Seats");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    showSeats();
                    break;

                case 2:
                    bookTicket();
                    break;

                case 3:
                    showBookings();
                    break;

                case 4:
                    cancelTicket();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
