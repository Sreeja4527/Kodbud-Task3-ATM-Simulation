import java.util.Scanner;

class ATM {

    private double balance;

    // Constructor
    ATM(double initialBalance) {
        balance = initialBalance;
    }

    // Check account balance
    void checkBalance() {
        System.out.printf("Current Balance: ₹%.2f%n", balance);
    }

    // Deposit money
    void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.printf("₹%.2f deposited successfully.%n", amount);
            System.out.printf("Updated Balance: ₹%.2f%n", balance);
        } else {
            System.out.println("Invalid amount! Deposit amount must be greater than 0.");
        }
    }

    // Withdraw money
    void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal amount must be greater than 0.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.printf("₹%.2f withdrawn successfully.%n", amount);
            System.out.printf("Remaining Balance: ₹%.2f%n", balance);
        }
    }
}

public class ATMSimulation {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Dummy PIN for simulation
        final int correctPin = 1234;

        // Initial account balance
        ATM atm = new ATM(5000.00);

        System.out.println("======================================");
        System.out.println("          WELCOME TO ATM");
        System.out.println("======================================");

        // PIN verification
        System.out.print("Enter your 4-digit PIN: ");
        int pin = scanner.nextInt();

        if (pin != correctPin) {
            System.out.println("Incorrect PIN. Access denied.");
            scanner.close();
            return;
        }

        System.out.println("Login successful!");

        int choice;

        // ATM menu loop
        do {

            System.out.println();
            System.out.println("======================================");
            System.out.println("              ATM MENU");
            System.out.println("======================================");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmount = scanner.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmount = scanner.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }

        } while (choice != 4);

        scanner.close();
    }
}