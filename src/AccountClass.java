class Account implements Comparable<Account> {
    String accountNumber;
    String name;
    double balance;

    public Account(String accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
    }

    // Comparable → sort by balances
    @Override
    public int compareTo(Account other) {
        return Double.compare(this.balance, other.balance);
    }

    @Override
    public String toString() {
        return accountNumber + " | " + name + " | Balance: " + balance;
    }
}