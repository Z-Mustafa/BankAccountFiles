import java.util.ArrayList;

public class BankAccount {

    // Private data
    private String accountHolderName;
    private long accountNumber;
    private String pin;
    private double balance;

    // Transaction history
    private ArrayList<Transaction> transactions =
            new ArrayList<>();


    // Constructor
    public BankAccount(
            String name,
            long number,
            String pin,
            double initialBalance
    ) {

        accountHolderName = name;
        accountNumber = number;
        this.pin = pin;
        balance = initialBalance;
    }


    // =====================================
    // GETTERS
    // =====================================

    public String getAccountHolderName() {

        return accountHolderName;
    }


    public long getAccountNumber() {

        return accountNumber;
    }


    public String getPin() {

        return pin;
    }


    public double getBalance() {

        return balance;
    }


    public ArrayList<Transaction> getTransactions() {

        return transactions;
    }


    // =====================================
    // VERIFY PIN
    // =====================================

    public boolean verifyPin(String enteredPin) {

        return pin.equals(enteredPin);
    }


    // =====================================
    // ADD TRANSACTION
    // =====================================

    public void addTransaction(
            String type,
            double amount
    ) {

        transactions.add(
                new Transaction(
                        type,
                        amount
                )
        );
    }


    // =====================================
    // DEPOSIT
    // =====================================

    public void deposit(double amount) {

        if (amount > 0) {

            balance = balance + amount;

            addTransaction(
                    "Deposit",
                    amount
            );

            System.out.println(
                    "₹" + amount +
                    " deposited successfully."
            );

            System.out.println(
                    "Current Balance: ₹" +
                    balance
            );

        } else {

            System.out.println(
                    "Invalid deposit amount!"
            );
        }
    }


    // =====================================
    // WITHDRAW
    // =====================================

    public void withdraw(double amount) {

        if (amount <= 0) {

            System.out.println(
                    "Invalid withdrawal amount!"
            );

        } else if (amount > balance) {

            System.out.println(
                    "Insufficient balance!"
            );

        } else {

            balance = balance - amount;

            addTransaction(
                    "Withdraw",
                    amount
            );

            System.out.println(
                    "₹" + amount +
                    " withdrawn successfully."
            );

            System.out.println(
                    "Current Balance: ₹" +
                    balance
            );
        }
    }


    // =====================================
    // CHECK BALANCE
    // =====================================

    public void checkBalance() {

        System.out.println(
                "Current Balance: ₹" +
                balance
        );
    }


    // =====================================
    // ACCOUNT DETAILS
    // =====================================

    public void displayAccountDetails() {

        System.out.println(
                "\n================================"
        );

        System.out.println(
                "        ACCOUNT DETAILS"
        );

        System.out.println(
                "================================"
        );

        System.out.println(
                "Account Holder : " +
                accountHolderName
        );

        System.out.println(
                "Account Number : " +
                accountNumber
        );

        System.out.println(
                "Balance        : ₹" +
                balance
        );
    }


    // =====================================
    // TRANSACTION HISTORY
    // =====================================

    public void displayTransactionHistory() {

        System.out.println(
                "\n========== TRANSACTION HISTORY =========="
        );

        if (transactions.isEmpty()) {

            System.out.println(
                    "No transactions available."
            );

        } else {

            int count = 1;

            for (
                    Transaction transaction :
                    transactions
            ) {

                System.out.print(
                        count + ". "
                );

                transaction.displayTransaction();

                count++;
            }
        }
    }
}