import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Interactive console front end for {@link BankAccount}.
 */
public class Main {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("100-200-300", "Demo Holder");
        Scanner in = new Scanner(System.in);
        System.out.println("Bank accounts - " + account.getHolderName() + " (" + account.getAccountNumber() + ")");
        while (true) {
            System.out.println("\n1) Deposit  2) Withdraw  3) Balance  4) History  5) Quit");
            System.out.print("Choose: ");
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> account.deposit(readAmount(in));
                    case "2" -> account.withdraw(readAmount(in));
                    case "3" -> System.out.println("Balance: " + account.getBalance());
                    case "4" -> account.getHistory().forEach(System.out::println);
                    case "5" -> {
                        System.out.println("Goodbye.");
                        return;
                    }
                    default -> System.out.println("Unknown option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static BigDecimal readAmount(Scanner in) {
        System.out.print("Amount: ");
        try {
            return new BigDecimal(in.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("not a number");
        }
    }
}
