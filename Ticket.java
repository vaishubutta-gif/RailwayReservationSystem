
public class Ticket {

    int pnr;
    Train train;
    Passenger passenger;

    // Constructor
    public Ticket(int pnr, Train train, Passenger passenger) {

        this.pnr = pnr;
        this.train = train;
        this.passenger = passenger;
    }

    // Display ticket details
    public void displayTicket() {

        System.out.println("\n===== TICKET DETAILS =====");

        System.out.println("PNR Number: " + pnr);
        System.out.println("Train Number: " + train.trainNo);
        System.out.println("Train Name: " + train.trainName);
        System.out.println("Source: " + train.source);
        System.out.println("Destination: " + train.destination);

        System.out.println("\n===== PASSENGER DETAILS =====");

        passenger.displayPassenger();

        System.out.println("==========================");
    }
}
