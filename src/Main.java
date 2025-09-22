import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Victim's details... Press enter if you want to skip any field that you don't know.");

        System.out.print("Full Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Birthday(YYYY/MM/DD): ");
        String bDay = scanner.nextLine();

        System.out.print("Favourite food: ");
        String food = scanner.nextLine();

        System.out.print("City: ");
        String city = scanner.nextLine();
    }
}
