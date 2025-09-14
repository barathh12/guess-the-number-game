import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the number between 0 to 10: ");
        int user = scan.nextInt();
        scan.nextLine();
        scan.close();
        int ai = rand.nextInt(0,11);
        if (user == ai) {
            System.out.println("You fool! 🤡");
        } else {
            System.out.println("Ohh Nooo😭");
        }
        System.out.println("your number: " + user);
        System.out.println("Our prediction: " + ai);
    }
}