import java.util.Scanner;

public class SimpleBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 1000.00;
        int choice;

        System.out.println("Welcome to Simple Bank");
        System.out.println("Starting balance: R" + balance);

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Your balance is: R" + balance);
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: ");
                double deposit = scanner.nextDouble();
                balance += deposit;
                System.out.println("Deposit successful. New balance: R" + balance);
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: ");
                double withdraw = scanner.nextDouble();
                if (withdraw > balance) {
                    System.out.println("Insufficient funds!");
                } else {
                    balance -= withdraw;
                    System.out.println("Withdraw successful. New balance: R" + balance);
                }
            } else if (choice == 4) {
                System.out.println("Thank you for using Simple Bank. Goodbye!");
            } else {
                System.out.println("Invalid option. Try again.");
            }
        } while (choice != 4);

        scanner.close();
    }
}