
import java.util.ArrayList;
import java.util.Scanner;

public class RailwayReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Train> trains = new ArrayList<>();
    static ArrayList<Ticket> tickets = new ArrayList<>();

    static int pnrCounter = 1001;

    // Initialize sample trains
    static void initializeTrains() {

        trains.add(new Train(101, "Mysuru Express",
                "Mysuru", "Bengaluru", 50));

        trains.add(new Train(102, "Hampi Express",
                "Hubballi", "Mysuru", 40));

        trains.add(new Train(103, "Kaveri Express",
                "Bengaluru", "Chennai", 60));
    }

    // Display train details
    static void displayTrains() {

        System.out.println("\n===== AVAILABLE TRAINS =====");

        for (Train t : trains) {
            t.displayTrain();
        }
    }

    // Check seat availability
    static void checkAvailability() {

        System.out.print("Enter Train Number: ");
        int number = readInteger();

        for (Train t : trains) {

            if (t.trainNo == number) {

                System.out.println("Train Name: " + t.trainName);
                System.out.println("Available Seats: "
                        + t.availableSeats);
                return;
            }
        }

        System.out.println("Train not found!");
    }

    // Book ticket
    static void bookTicket() {

        System.out.print("Enter Train Number: ");
        int number = readInteger();

        for (Train t : trains) {

            if (t.trainNo == number) {

                if (t.availableSeats <= 0) {
                    System.out.println("No seats available!");
                    return;
                }

                System.out.print("Enter Passenger Name: ");
                String name = sc.nextLine().trim();

                while (name.isEmpty()) {
                    System.out.print("Name cannot be empty. Enter again: ");
                    name = sc.nextLine().trim();
                }

                int age;

                while (true) {

                    System.out.print("Enter Age: ");
                    age = readInteger();

                    if (age > 0 && age <= 120) {
                        break;
                    }

                    System.out.println("Please enter a valid age!");
                }

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine().trim();

                while (gender.isEmpty()) {
                    System.out.print("Gender cannot be empty. Enter again: ");
                    gender = sc.nextLine().trim();
                }

                String phone;

                while (true) {

                    System.out.print("Enter Phone Number: ");
                    phone = sc.nextLine().trim();

                    if (phone.matches("[0-9]{10}")) {
                        break;
                    }

                    System.out.println(
                            "Enter a valid 10-digit phone number!");
                }

                Passenger p = new Passenger(
                        name, age, gender, phone);

                Ticket ticket = new Ticket(
                        pnrCounter++, t, p);

                tickets.add(ticket);
                t.availableSeats--;

                System.out.println("\nTicket Booked Successfully!");
                ticket.displayTicket();

                return;
            }
        }

        System.out.println("Train not found!");
    }

    // Cancel reservation
    static void cancelReservation() {

        System.out.print("Enter PNR Number: ");
        int pnr = readInteger();

        for (int i = 0; i < tickets.size(); i++) {

            Ticket ticket = tickets.get(i);

            if (ticket.pnr == pnr) {

                ticket.train.availableSeats++;

                tickets.remove(i);

                System.out.println(
                        "Ticket Cancelled Successfully!");

                return;
            }
        }

        System.out.println("Invalid PNR Number!");
    }

    // Display passenger details
    static void displayPassengerDetails() {

        if (tickets.isEmpty()) {

            System.out.println("No passenger records found!");
            return;
        }

        System.out.println("\n===== PASSENGER DETAILS =====");

        for (Ticket ticket : tickets) {
            ticket.displayTicket();
        }
    }

    // Read valid integer input
    static int readInteger() {

        while (true) {

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.print(
                        "Invalid input! Enter a number: ");
            }
        }
    }
	
// Search train by name
static void searchTrain() {

    System.out.print("Enter Train Name: ");
    String searchName = sc.nextLine().trim();

    boolean found = false;

    for (Train t : trains) {

        if (t.trainName.toLowerCase()
                .contains(searchName.toLowerCase())) {

            t.displayTrain();
            found = true;
        }
    }

    if (!found) {
        System.out.println("No matching train found!");
    }
}
static void displaySeatStatus() {

    System.out.println("\n===== TRAIN SEAT STATUS =====");

    for (Train t : trains) {
        System.out.println("Train: " + t.trainName);
        t.displaySeatStatus();
        System.out.println("----------------------");
    }
}
static void displayPassengerCount() {
    System.out.println("\n===== PASSENGER COUNT =====");
    System.out.println("Total Booked Passengers: " + tickets.size());
}
static void searchPassengerByName() {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Passenger Name: ");
    String searchName = sc.nextLine();

    boolean found = false;

    for (Ticket ticket : tickets) {

        if (ticket.passenger.name.equalsIgnoreCase(searchName)) {

            ticket.displayTicket();
            found = true;
        }
    }

    if (!found) {
        System.out.println("Passenger not found!");
    }
}

static void displayBookingHistory() {

    System.out.println("\n===== BOOKING HISTORY =====");

    if (tickets.isEmpty()) {
        System.out.println("No booking history available.");
        return;
    }

    for (Ticket ticket : tickets) {

        System.out.println("PNR Number: " + ticket.pnr);
        System.out.println("Passenger Name: " + ticket.passenger.name);
        System.out.println("Train Number: " + ticket.train.trainNo);
        System.out.println("Train Name: " + ticket.train.trainName);
        System.out.println("Source: " + ticket.train.source);
        System.out.println("Destination: " + ticket.train.destination);

        System.out.println("--------------------------");
    }
}

    // Main method
    public static void main(String[] args) {

        initializeTrains();

        while (true) {

            System.out.println(
                    "\n===== RAILWAY RESERVATION SYSTEM =====");

            System.out.println("1. Display Train Details");
            System.out.println("2. Check Seat Availability");
            System.out.println("3. Book Train Ticket");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Display Passenger Details");
            System.out.println("6. Exit");
            System.out.println("7. Search Train");
  	    System.out.println("8. Display Seat Status");
	    System.out.println("9. Display Passenger Count");
            System.out.println("10. Search Passenger by Name");
            System.out.println("11. Display Booking History");

            System.out.print("Enter Your Choice: ");

            int choice = readInteger();

            switch (choice) {

                case 1:
                    displayTrains();
                    break;

                case 2:
                    checkAvailability();
                    break;

                case 3:
                    bookTicket();
                    break;

                case 4:
                    cancelReservation();
                    break;

                case 5:
                    displayPassengerDetails();
                    break;

                case 6:
                    System.out.println(
                            "Thank you for using Railway Reservation System!");
sc.close();
                    return;
                case 7:
    searchTrain();
    break;
		case 8:
    displaySeatStatus();
    break;
		case 9:
    displayPassengerCount();
    break;
                 case 10:
    searchPassengerByName();
    break; 
                 case 11:
    displayBookingHistory();
    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
