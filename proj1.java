public class proj1 {
    public static void main(String[] args) {

        rh history = new rh();

        history.addRide(new Ride(1, "Chennai", "Bangalore", 1200));
        history.addRide(new Ride(2, "Hyderabad", "Chennai", 900));
        history.addRide(new Ride(3, "Delhi", "Mumbai", 2000));

        System.out.println("All Rides:");
        history.displayRides();

        System.out.println("\nSearch for Chennai:");
        history.searchRide("Chennai");

        System.out.println("\nDelete last ride:");
        history.deleteLastRide();
        history.displayRides();

        System.out.println("\nReversed Ride History:");
        history.reverseHistory();
        history.displayRides();
    }
    
}      
class Ride {
    int rideId;
    String pickup;
    String drop;
    double fare;

    Ride(int rideId, String pickup, String drop, double fare) {
        this.rideId = rideId;
        this.pickup = pickup;
        this.drop = drop;
        this.fare = fare;
    }

    @Override
    public String toString() {
        return "RideID: " + rideId +
               ", Pickup: " + pickup +
               ", Drop: " + drop +
               ", Fare: " + fare;
    }
}

class Node {
    Ride data;
    Node next;

    Node(Ride data) {
        this.data = data;
        this.next = null;
    }
}

class rh {
    Node head;

    public void addRide(Ride r) {
        Node newNode = new Node(r);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public void deleteLastRide() {
        if (head == null) {
            System.out.println("No rides to delete.");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }

    public void displayRides() {
        if (head == null) {
            System.out.println("No rides available.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public void searchRide(String location) {
        Node temp = head;
        boolean found = false;
        while (temp != null) {
            if (temp.data.pickup.equalsIgnoreCase(location) ||
                temp.data.drop.equalsIgnoreCase(location)) {
                System.out.println(temp.data);
                found = true;
            }
            temp = temp.next;
        }
        if (!found) {
            System.out.println("No ride found for location: " + location);
        }
    }
    public void reverseHistory() {
        Node prev = null;
        Node curr = head;
        Node next = null;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
}
