public class Transaction {

    private String type;
    private double amount;

    // Constructor
    public Transaction(String type, double amount) {

        this.type = type;
        this.amount = amount;
    }

    // Getter for transaction type
    public String getType() {

        return type;
    }

    // Getter for transaction amount
    public double getAmount() {

        return amount;
    }

    // Display transaction
    public void displayTransaction() {

        if (type.equals("Deposit")) {

            System.out.println(
                    "Deposit   +₹" + amount
            );

        } else if (type.equals("Withdraw")) {

            System.out.println(
                    "Withdraw  -₹" + amount
            );
        }
    }
}