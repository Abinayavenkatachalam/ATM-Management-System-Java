import java.util.Scanner;

public class ATM {
    private UserAccount account;
    private Scanner sc = new Scanner(System.in);

    ATM(UserAccount account) {
        this.account = account;
    }

    public void start() {
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!account.validatePin(pin)) {
            System.out.println("Invalid PIN. Access denied.");
            return;
        }

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;

                case 4:
                    System.out.println("Thank you for using ATM.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
