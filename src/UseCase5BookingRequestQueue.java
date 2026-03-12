import java.util.LinkedList;
import java.util.Queue;

// Reservation class representing a booking request
class Reservation {

    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public void display() {
        System.out.println("Guest: " + guestName + " | Room Type: " + roomType);
    }
}

// Main class for UC5
public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        // Queue to store booking requests
        Queue<Reservation> bookingQueue = new LinkedList<>();

        System.out.println("Booking Request Queue (First-Come-First-Served)\n");

        // Guests submit booking requests
        Reservation r1 = new Reservation("John", "Single");
        Reservation r2 = new Reservation("Alice", "Double");
        Reservation r3 = new Reservation("David", "Suite");

        // Add requests to queue
        bookingQueue.add(r1);
        bookingQueue.add(r2);
        bookingQueue.add(r3);

        System.out.println("Booking requests received...\n");

        // Display queued requests
        System.out.println("Requests in Queue:");

        for (Reservation r : bookingQueue) {
            r.display();
        }

        System.out.println("\nRequests are waiting to be processed...");
    }
}