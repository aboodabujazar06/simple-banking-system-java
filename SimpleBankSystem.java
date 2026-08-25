import java.util.Scanner;

public class SimpleBankSystem
{
    static Scanner in = new Scanner(System.in);

    static String name;
    static double balance = 0;
    static boolean accountCreated = false;

    public static void main(String[] args)
    {
        char choice;

        do
        {
            System.out.print(
                "\nMain Menu:\n" +
                "a: Create an account\n" +
                "b: Deposit\n" +
                "c: Withdraw\n" +
                "d: Show balance\n" +
                "e: Exit\n" +
                "Choose an option: "
            );

            choice = in.next().toLowerCase().charAt(0);

            switch (choice)
            {
                case 'a':
                    createAnAccount();
                    break;

                case 'b':
                    deposit();
                    break;

                case 'c':
                    withdraw();
                    break;

                case 'd':
                    viewBalance();
                    break;

                case 'e':
                    System.out.println(
                        "Thank you for using Simple Banking System."
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }
        }
        while (choice != 'e');

        in.close();
    }

    public static void createAnAccount()
    {
        if (accountCreated)
        {
            System.out.println("Account already exists.");
            return;
        }

        System.out.print("Enter your name: ");

        // Consume the newline remaining after reading the menu choice
        in.nextLine();
        name = in.nextLine();

        balance = 0;
        accountCreated = true;

        System.out.println(
            "Welcome " + name + ", your account was created successfully."
        );
    }

    public static void deposit()
    {
        if (!accountCreated)
        {
            System.out.println("Please create an account first.");
            return;
        }

        System.out.print("Enter an amount to deposit: ");
        double amount = in.nextDouble();

        if (amount <= 0)
        {
            System.out.println("Invalid amount.");
        }
        else
        {
            balance += amount;
            System.out.println("Deposit successful.");
        }
    }

    public static void withdraw()
    {
        if (!accountCreated)
        {
            System.out.println("Please create an account first.");
            return;
        }

        System.out.print("Enter an amount to withdraw: ");
        double amount = in.nextDouble();

        if (amount <= 0 || amount > balance)
        {
            System.out.println(
                "Invalid amount or insufficient balance."
            );
        }
        else
        {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    public static void viewBalance()
    {
        if (!accountCreated)
        {
            System.out.println("Please create an account first.");
            return;
        }

        System.out.printf(
            "Your current balance is %.2f%n",
            balance
        );
    }
}
