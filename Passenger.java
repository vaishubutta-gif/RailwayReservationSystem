
public class Passenger {

    String name;
    int age;
    String gender;
    String phone;

    // Constructor
    public Passenger(String name, int age,
                     String gender, String phone) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }

    // Display passenger details
    public void displayPassenger() {

        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone Number: " + phone);

        System.out.println("--------------------------");
    }
}
