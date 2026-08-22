import java.io.*;
import java.util.ArrayList;

public class DataManager {

    private static final String ACCOUNT_FILE =
            "accounts.txt";

    private static final String TRANSACTION_FILE =
            "transactions.txt";


    // =====================================
    // SAVE ACCOUNTS
    // =====================================

    public static void saveAccounts(
            ArrayList<BankAccount> accounts
    ) {

        try {

            FileWriter writer =
                    new FileWriter(
                            ACCOUNT_FILE
                    );

            for (BankAccount account : accounts) {

                writer.write(
                        account.getAccountNumber()
                        + "|"
                        + account.getAccountHolderName()
                        + "|"
                        + account.getPin()
                        + "|"
                        + account.getBalance()
                        + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error while saving account data!"
            );
        }
    }


    // =====================================
    // LOAD ACCOUNTS
    // =====================================

    public static ArrayList<BankAccount>
    loadAccounts() {

        ArrayList<BankAccount> accounts =
                new ArrayList<>();

        File file =
                new File(ACCOUNT_FILE);


        // If file doesn't exist
        if (!file.exists()) {

            return accounts;
        }


        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    ACCOUNT_FILE
                            )
                    );

            String line;


            while (
                    (line = reader.readLine())
                    != null
            ) {

                String[] data =
                        line.split("\\|");


                // Check correct data format
                if (data.length != 4) {

                    continue;
                }


                long accountNumber =
                        Long.parseLong(data[0]);

                String name =
                        data[1];

                String pin =
                        data[2];

                double balance =
                        Double.parseDouble(data[3]);


                BankAccount account =
                        new BankAccount(
                                name,
                                accountNumber,
                                pin,
                                balance
                        );


                accounts.add(account);
            }


            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error while loading account data!"
            );
        }


        return accounts;
    }


    // =====================================
    // SAVE TRANSACTIONS
    // =====================================

    public static void saveTransactions(
            ArrayList<BankAccount> accounts
    ) {

        try {

            FileWriter writer =
                    new FileWriter(
                            TRANSACTION_FILE
                    );


            for (BankAccount account : accounts) {

                for (
                        Transaction transaction :
                        account.getTransactions()
                ) {

                    writer.write(
                            account.getAccountNumber()
                            + "|"
                            + transaction.getType()
                            + "|"
                            + transaction.getAmount()
                            + "\n"
                    );
                }
            }


            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error while saving transactions!"
            );
        }
    }


    // =====================================
    // LOAD TRANSACTIONS
    // =====================================

    public static void loadTransactions(
            ArrayList<BankAccount> accounts
    ) {

        File file =
                new File(TRANSACTION_FILE);


        if (!file.exists()) {

            return;
        }


        try {

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(
                                    TRANSACTION_FILE
                            )
                    );

            String line;


            while (
                    (line = reader.readLine())
                    != null
            ) {

                String[] data =
                        line.split("\\|");


                if (data.length != 3) {

                    continue;
                }


                long accountNumber =
                        Long.parseLong(data[0]);

                String type =
                        data[1];

                double amount =
                        Double.parseDouble(data[2]);


                BankAccount account =
                        findAccount(
                                accounts,
                                accountNumber
                        );


                if (account != null) {

                    account.addTransaction(
                            type,
                            amount
                    );
                }
            }


            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error while loading transactions!"
            );
        }
    }


    // =====================================
    // FIND ACCOUNT
    // =====================================

    private static BankAccount findAccount(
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
}