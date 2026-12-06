

public class Train {

    int trainNo;
    String trainName;
    String source;
    String destination;
    int totalSeats;
    int availableSeats;

    // Constructor
    public Train(int trainNo, String trainName,
                 String source, String destination,
                 int totalSeats) {

        this.trainNo = trainNo;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    // Display train details
    public void displayTrain() {

        System.out.println("Train Number: " + trainNo);
        System.out.println("Train Name: " + trainName);
        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination);
        System.out.println("Available Seats: " + availableSeats);

        System.out.println("--------------------------");
    }

    // Display seat information
    public void displaySeatStatus() {

        System.out.println("Total Seats: " + totalSeats);
        System.out.println("Available Seats: " + availableSeats);
        System.out.println("Booked Seats: "
                + (totalSeats - availableSeats));
    }
}

