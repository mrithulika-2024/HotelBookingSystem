import java.util.LinkedList;
import java.util.Queue;

public class BookingQueue {

    private Queue<Reservation> queue;

    public BookingQueue() {

        queue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {

        queue.add(reservation);
        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    public Reservation getNextRequest() {

        return queue.poll();
    }

    public boolean hasRequests() {

        return !queue.isEmpty();
    }
}