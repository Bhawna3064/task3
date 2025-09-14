import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("Welcome to the ATM");
        System.out.print("Enter User ID: ");
        String userId = scanner.next();
        System.out.print("Enter PIN: ");
        String pin = scanner.next();

        User user = bank.authenticate(userId, pin);
        if (user != null) {
            System.out.println("Login successful!");
            ATMOperations operations = new ATMOperations();
            operations.start(user, bank);
        } else {
            System.out.println("Invalid credentials. Access denied.");
        }
    }
}
