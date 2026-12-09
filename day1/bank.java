class BankAccount {

    String accountHolder;
    double balance;

    BankAccount(String name, double initialBalance) {

        accountHolder = name;
        balance = initialBalance;
    }

    void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid amount");
        }
    }

    void displayBalance() {

        System.out.println("Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class bank {

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount("Prashant", 1000);

        account.deposit(500);

        account.displayBalance();
    }
}