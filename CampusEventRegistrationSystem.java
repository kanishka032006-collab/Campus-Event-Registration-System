import java.util.Scanner;

public class CampusEventRegistrationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Variables and Data Types

        String studentName;
        int participants;
        float discount;
        double registrationFee = 500.00;
        double totalAmount;
        char eventCategory;
        boolean hasStudentID;

        System.out.println("================================");
        System.out.println(" CAMPUS EVENT REGISTRATION");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();

        System.out.print("Enter Number of Participants: ");
        participants = sc.nextInt();

        System.out.print("Enter Event Category (T/C): ");
        eventCategory = sc.next().charAt(0);

        System.out.print("Do you have Student ID? (true/false): ");
        hasStudentID = sc.nextBoolean();

        System.out.print("Enter Discount Percentage: ");
        discount = sc.nextFloat();

        totalAmount = registrationFee * participants;

        if (hasStudentID) {
            totalAmount = totalAmount -
                    (totalAmount * discount / 100);
        }

        System.out.println("\n========== REGISTRATION DETAILS ==========");

        System.out.println("Student Name: " + studentName);
        System.out.println("Participants: " + participants);
        System.out.println("Event Category: " + eventCategory);
        System.out.println("Student ID Verified: " + hasStudentID);
        System.out.println("Registration Fee: " + registrationFee);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Total Amount: Rs." + totalAmount);

        System.out.println("==========================================");

        sc.close();
    }
}