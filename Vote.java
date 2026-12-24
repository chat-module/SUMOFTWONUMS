import java.util.Scanner;

public class Vote {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else if (age >= 0) {
            System.out.println("You are not eligible to vote. Wait " + (18 - age) + " more year(s).");
        } else {
            System.out.println("Invalid age entered.");
        }

        scanner.close();
    }
}