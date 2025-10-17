/**
 * BankAccount class does the following:
 * 1) Creates a no argument constructor that sets the balance, deposit, withdraw, and interest to 0, and the 
 *    the monthlyIntRate to 0.044 divided by 12.
 * 2) makeDeposit methods increase the account balance by the deposit value and saves the total deposits.
 * 3) makeWithdraw methods subtract the withdrawls from the total balance and saves the withdraw ammounts.
 * 4) Get methods return the values of balance, deposits, withdrawls, and interests.
 *
 * @author Luke Piedrahita
 * @version v1.2
 * @since 10/17/2025
 */

public class BankAccount
{
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;
    
    /**
     * This constructor sets the starting values equal to 0 and the 
     * monthlyRate to 0.044/12.
     */
    
    public BankAccount()
    {
        balance = 0.0;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = 0.044/12;
    }
    
    /**
     * This constructor sets the int inBalance to the starting balance and sets the monthlyIntRate to the interest rate
     * divided by 100 and then divided again by 12, representing the monthly value.
     * @param inBalance The starting balance inputted from the user.
     * @Param intRate The interest rate inputted by the user in the BankAccountDemo class.
     */
    
    public BankAccount(int inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }
    
    /**
     * This constructor sets the int inBalance to the starting balance and sets the monthlyIntRate to the interest rate
     * divided by 100 and then divided again by 12, representing the monthly value.
     * @param inBalance The starting balance inputted from the user.
     * @Param intRate The interest rate inputted by the user in the BankAccountDemo class.
     */
    
    public BankAccount(double inBalance, double intRate)
    {
        balance = inBalance;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }
    
    /**
     * This cmethod takes the add value, which is the value of a deposit, and adds it to the balance and deposit values.
     * @param add The double value that represents the deposit added to balance.
     */
    
    public void makeDeposit (double add)
    {
        balance += add;
        deposit += add;
    }
    
    /**
     * This method takes the add value, which is the value of a deposit, and adds it to the balance and deposit values.
     * @param add The int value that represents the deposit added to balance.
     */
    
    public void makeDeposit (int add)
    {
        balance += add;
        deposit += add;
    }
    
    /**
     * This method takes the sub value, which is the value of a withdraw, adds it to to the withdraw and subtracts it
     * from the overall balance.
     * @param sub The double value that represents the withdraw value.
     */
    
    public void makeWithdraw (double sub)
    {
        balance -= sub;
        withdraw += sub;
    }
    
    /**
     * This method takes the sub value, which is the value of a withdraw, adds it to to the withdraw and subtracts it
     * from the overall balance.
     * @param sub The int value that represents the withdraw value.
     */
    
    public void makeWithdraw (int sub)
    {
        balance -= sub;
        withdraw += sub;
    }
    
    /**
     * This method starts by calculating the month interest by multiplying balance by the monthly interest rate.
     * The balance is updated by adding the monthly interest total. Then the overall interest value is updated by
     * adding the monthly interest total.
     */
    
    public void calcInterest ()
    {
        if (balance > 0)
        {
            double totalMonthInt = balance * monthlyIntRate;
            balance += totalMonthInt;
            interest += totalMonthInt;
        }
    }
    
    /**
     * The getBalance method returns the balance.
     * @return The value for balance.
     */
    
    public double getBalance()
    {
        return balance;
    }
    
     /**
     * The getDeposit method returns the deposit value.
     * @return The value for deposit.
     */
    
    public double getDeposit()
    {
        return deposit;
    }
    
     /**
     * The getWithdraw method returns the balance.
     * @return The value for withdraw.
     */
    
    public double getWithdraw()
    {
        return withdraw;
    }
    
     /**
     * The getInterest method returns the interest value.
     * @return The value for interest.
     */
    
    public double getInterest()
    {
        return interest;
    }
}