import java.util.ArrayList;
import java.util.Scanner;

public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        // Load saved accounts
        ArrayList<BankAccount> accounts =
                DataManager.loadAccounts();


        // Load saved transactions
        DataManager.loadTransactions(accounts);


        int choice = 0;


        // =====================================
        // MAIN MENU
        // =====================================

        do {

            System.out.println(
                    "\n================================"
            );

            System.out.println(
                    "     BANK ACCOUNT MANAGEMENT"
            );

            System.out.println(
                    "================================"
            );

            System.out.println(
                    "1. Create Account"
            );

            System.out.println(
                    "2. Deposit Money"
            );

            System.out.println(
                    "3. Withdraw Money"
            );

            System.out.println(
                    "4. Check Balance"
            );

            System.out.println(
                    "5. Account Details"
            );

            System.out.println(
                    "6. Search Account"
            );

            System.out.println(
                    "7. Show All Accounts"
            );

            System.out.println(
                    "8. Transaction History"
            );

            System.out.println(
                    "9. Exit"
            );


            System.out.print(
                    "\nEnter your choice: "
            );


            // =====================================
            // CHOICE INPUT
            // =====================================

            try {

                choice = sc.nextInt();

            } catch (Exception e) {

                System.out.println(
                        "Invalid input! Please enter a number."
                );

                sc.nextLine();

                continue;
            }


            // =====================================
            // SWITCH
            // =====================================

            switch (choice) {


                // =================================
                // CREATE ACCOUNT
                // =================================

                case 1:

                    sc.nextLine();


                    System.out.println(
                            "\n--- CREATE ACCOUNT ---"
                    );


                    System.out.print(
                            "Enter Account Holder Name: "
                    );

                    String name =
                            sc.nextLine();


                    // Account Number
                    System.out.print(
                            "Enter Account Number: "
                    );

                    long number;


                    try {

                        number =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    // Check duplicate account
                    if (
                            findAccount(
                                    accounts,
                                    number
                            ) != null
                    ) {

                        System.out.println(
                                "Account number already exists!"
                        );

                        break;
                    }


                    // PIN
                    System.out.print(
                            "Create a 4-digit PIN: "
                    );

                    String pin =
                            sc.next();


                    // Validate PIN
                    if (
                            !pin.matches("\\d{4}")
                    ) {

                        System.out.println(
                                "PIN must contain exactly 4 digits!"
                        );

                        break;
                    }


                    // Initial deposit
                    System.out.print(
                            "Enter Initial Deposit: "
                    );

                    double balance;


                    try {

                        balance =
                                sc.nextDouble();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid amount!"
                        );

                        sc.nextLine();

                        break;
                    }


                    // Negative balance check
                    if (balance < 0) {

                        System.out.println(
                                "Initial deposit cannot be negative!"
                        );

                        break;
                    }


                    // Create account
                    BankAccount newAccount =
                            new BankAccount(
                                    name,
                                    number,
                                    pin,
                                    balance
                            );


                    // Add account
                    accounts.add(
                            newAccount
                    );


                    // Save account
                    DataManager.saveAccounts(
                            accounts
                    );


                    System.out.println(
                            "Account created successfully!"
                    );

                    break;


                // =================================
                // DEPOSIT
                // =================================

                case 2:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long depositAccount;


                    try {

                        depositAccount =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount depositObj =
                            findAccount(
                                    accounts,
                                    depositAccount
                            );


                    if (depositObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        depositObj
                                )
                        ) {

                            System.out.print(
                                    "Enter amount to deposit: "
                            );


                            double amount;


                            try {

                                amount =
                                        sc.nextDouble();

                            } catch (Exception e) {

                                System.out.println(
                                        "Invalid amount!"
                                );

                                sc.nextLine();

                                break;
                            }


                            depositObj.deposit(
                                    amount
                            );


                            // Save changes
                            DataManager.saveAccounts(
                                    accounts
                            );

                            DataManager.saveTransactions(
                                    accounts
                            );
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // WITHDRAW
                // =================================

                case 3:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long withdrawAccount;


                    try {

                        withdrawAccount =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount withdrawObj =
                            findAccount(
                                    accounts,
                                    withdrawAccount
                            );


                    if (withdrawObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        withdrawObj
                                )
                        ) {

                            System.out.print(
                                    "Enter amount to withdraw: "
                            );


                            double amount;


                            try {

                                amount =
                                        sc.nextDouble();

                            } catch (Exception e) {

                                System.out.println(
                                        "Invalid amount!"
                                );

                                sc.nextLine();

                                break;
                            }


                            withdrawObj.withdraw(
                                    amount
                            );


                            // Save changes
                            DataManager.saveAccounts(
                                    accounts
                            );

                            DataManager.saveTransactions(
                                    accounts
                            );
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // CHECK BALANCE
                // =================================

                case 4:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long balanceAccount;


                    try {

                        balanceAccount =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount balanceObj =
                            findAccount(
                                    accounts,
                                    balanceAccount
                            );


                    if (balanceObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        balanceObj
                                )
                        ) {

                            balanceObj.checkBalance();
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // ACCOUNT DETAILS
                // =================================

                case 5:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long detailsAccount;


                    try {

                        detailsAccount =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount detailsObj =
                            findAccount(
                                    accounts,
                                    detailsAccount
                            );


                    if (detailsObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        detailsObj
                                )
                        ) {

                            detailsObj
                                    .displayAccountDetails();
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // SEARCH ACCOUNT
                // =================================

                case 6:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long searchNumber;


                    try {

                        searchNumber =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount searchObj =
                            findAccount(
                                    accounts,
                                    searchNumber
                            );


                    if (searchObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        searchObj
                                )
                        ) {

                            System.out.println(
                                    "Account found!"
                            );

                            searchObj
                                    .displayAccountDetails();
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // SHOW ALL ACCOUNTS
                // =================================

                case 7:

                    System.out.println(
                            "\n--- ALL ACCOUNTS ---"
                    );


                    if (accounts.isEmpty()) {

                        System.out.println(
                                "No accounts available."
                        );

                    } else {

                        for (
                                BankAccount account :
                                accounts
                        ) {

                            account
                                    .displayAccountDetails();
                        }
                    }

                    break;


                // =================================
                // TRANSACTION HISTORY
                // =================================

                case 8:

                    System.out.print(
                            "\nEnter Account Number: "
                    );

                    long transactionAccount;


                    try {

                        transactionAccount =
                                sc.nextLong();

                    } catch (Exception e) {

                        System.out.println(
                                "Invalid account number!"
                        );

                        sc.nextLine();

                        break;
                    }


                    BankAccount transactionObj =
                            findAccount(
                                    accounts,
                                    transactionAccount
                            );


                    if (transactionObj != null) {


                        // PIN authentication
                        if (
                                authenticate(
                                        sc,
                                        transactionObj
                                )
                        ) {

                            transactionObj
                                    .displayTransactionHistory();
                        }


                    } else {

                        System.out.println(
                                "Account not found!"
                        );
                    }

                    break;


                // =================================
                // EXIT
                // =================================

                case 9:

                    // Save before exit
                    DataManager.saveAccounts(
                            accounts
                    );

                    DataManager.saveTransactions(
                            accounts
                    );


                    System.out.println(
                            "\nThank you for using our Bank System!"
                    );

                    break;


                // =================================
                // INVALID CHOICE
                // =================================

                default:

                    System.out.println(
                            "Invalid choice!"
                    );
            }


        } while (choice != 9);


        sc.close();
    }


    // =========================================
    // FIND ACCOUNT
    // =========================================

    static BankAccount findAccount(
            ArrayList<BankAccount> accounts,
            long accountNumber
    ) {

        for (BankAccount account : accounts) {

            if (
                    account.getAccountNumber()
                    == accountNumber
            ) {

                return account;
            }
        }

        return null;
    }


    // =========================================
    // PIN AUTHENTICATION
    // =========================================

    static boolean authenticate(
            Scanner sc,
            BankAccount account
    ) {

        System.out.print(
                "Enter 4-digit PIN: "
        );


        String enteredPin =
                sc.next();


        if (
                account.verifyPin(
                        enteredPin
                )
        ) {

            System.out.println(
                    "Login successful!"
            );

            return true;

        } else {

            System.out.println(
                    "Incorrect PIN!"
            );

            return false;
        }
    }
}