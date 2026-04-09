import java.util.*;

public class Main {
    public static void main(String[] args) {

        // 🔹 Map → store accounts (accountNumber → Account)
        Map<String, Account> bank = new HashMap<>();

        // Add accounts
        bank.put("001", new Account("001", "Jamal", 5000));
        bank.put("002", new Account("002", "John", 2000));
        bank.put("003", new Account("003", "Ada", 8000));

        // 🔹 Convert Map → List (for sorting)
        List<Account> accountList = new ArrayList<>(bank.values());

        System.out.println("=== Original List ===");
        for (Account acc : accountList) {
            System.out.println(acc);
        }

        // 🔹 Sort using Comparable (by balance)
        Collections.sort(accountList);

        System.out.println("\n=== Sorted by Balance ===");
        for (Account acc : accountList) {
            System.out.println(acc);
        }

        // 🔹 Sort using Comparator (by name)
        Collections.sort(accountList);

        System.out.println("\n=== Sorted by Name ===");
        for (Account acc : accountList) {
            System.out.println(acc);
        }

        // 🔹 Example: Withdraw money using Map
        Account acc = bank.get("001");
        acc.balance -= 1000;

        System.out.println("\nAfter Withdrawal (001):");
        System.out.println(bank.get("001"));
    }
}
