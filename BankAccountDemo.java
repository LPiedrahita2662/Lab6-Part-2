import java.util.Scanner;
/**
 * BankAccountDemo class does the following:
 * 1) Prompts the user to chose between whole dollars or currency.
 * 2) Depending on the selection, either the useWholeDollarMode or useCurrencyMode method is called.
 * 3) Inside the methods, collecting balance, interest rates, and number of months are collected.
 * 4) BankAccount object is used to get values.
 * 4) Final numbers are printed for balance, deposits, withdrawls, and interest.
 *
 * @author Luke Piedrahita
 * @version v1.1
 * @since 10/17/2025
 */

public class BankAccountDemo
{
    public static void main (String[] args)
    {
        int option = 0;
        Scanner keyboard = new Scanner(System.in);
        
        while (option != 1 && option != 2)
        {
            System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
            option = keyboard.nextInt();
        }
        
        if (option == 1)
        {
            useWholeDollarMode();
        }
        else
        {
            useCurrencyMode();
        }
    }
    
    /**
    * useWholeDollarMode asks the user for the starting balance, the interest, and
    the number of months to
    * process. A BankAccount object is created with balance and interest rates as
    args.
    * A loop runs based on number of months to process. For each month deposits,
    withdraws,
    * and interest rate is calculated. After the loop processes, ending balance,
    total deposits,
    * total withdraws, and total interest is displayed.
    */
   
    public static void useWholeDollarMode()
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("What is your starting balance: $");
        int balance = keyboard.nextInt();
        
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        
        System.out.println("===============================");
        BankAccount bankAccount = new BankAccount(balance, intRate);
        
        for(int i=1; i<=counter; i++)
        {
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextInt());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextInt());
            bankAccount.calcInterest();
        }
        
        System.out.printf("\nEnding balance: $%,.2f",bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f",bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f",bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f",bankAccount.getInterest());
        System.out.println();
        System.out.println();
    }
    
    /**
    * useCurrencyMode asks the user for the starting balance, the interest, and
      the number of months to
    * process. A BankAccount object is created with balance and interest rates as
      args.
    * A loop runs based on number of months to process. For each month deposits,
      withdraws,
    * and interest rate is calculated. After the loop processes, ending balance,
    total deposits,
    * total withdraws, and total interest is displayed.
    */
   
    public static void useCurrencyMode()
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("What is your starting balance: $");
        double balance = keyboard.nextDouble();
        
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        
        System.out.println("===============================");
        BankAccount bankAccount = new BankAccount(balance, intRate);
        
        for(int i=1;i<=counter;i++)
        {
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextDouble());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextDouble());
            bankAccount.calcInterest();
        }
        
        System.out.printf("\nEnding balance: $%,.2f",bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f",bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f",bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f",bankAccount.getInterest());
        System.out.println();
        System.out.println();
    }
}