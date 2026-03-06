import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      WELCOME TO BOOK MY STAY");
        System.out.println("=================================");

        System.out.println("1. View Rooms");
        System.out.println("2. Book Room");
        System.out.println("3. Exit");

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice) {
            case 1:
                System.out.println("Viewing available rooms...");
                break;

            case 2:
                System.out.println("Room booking selected...");
                break;

            case 3:
                System.out.println("Thank you for using Book My Stay!");
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
}