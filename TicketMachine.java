/**
 * TicketMachine models a ticket machine that issues
 * flat-fare tickets.
 * The price of a ticket is specified via the constructor.
 * Instances will check to ensure that a user only enters
 * sensible amounts of money, and will only print a ticket
 * if enough money has been input.
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 7.1
 */
public class TicketMachine
{
    // The price of a ticket from this machine.
    private int price;
    // The amount of money entered by a customer so far.
    private int balance;
    // The total amount of money collected by this machine.
    private int total;

    /**
     * Create a machine that issues tickets of the given price.
     */
    public TicketMachine(int cost)
    {
        price = cost;
        balance = 0;
        total = 0;
    }

    /**
     * @Return The price of a ticket.
     */
    public int getPrice()
    {
        return price;
    }

    /**
     * Return The amount of money already inserted for the next ticket.
     */
    public int getBalance()
    {
        return balance;
    }

    /**
     * Receive an amount of money from a customer.
     * Check that the amount is sensible.
     * this is question 49
     */
    public void insertMoney(int amount)
    {
        if(amount >= 0) {
            total += amount;
        }
        else {
            System.out.println("Use a positive amount rather than: " + amount);
        }
    }
    public int emptyMachine()
    {
        int amountToReturn = total;
        total = 0;
        return amountToReturn;
    }
    /**
     * question 57
     */
    public void affordable(int budget)
    {
        if (price > budget) {
            System.out.println("too expensive");

        } else {
            System.out.println("Just right");
        }
        
    }
    /**
     * Print a ticket if enough money has been inserted, and
     * reduce the current balance by the ticket price. Print
     * an error message if more money is required.
     * question 63
     */
    public void printTicket()
    {
        int amountLeftToPay = price - balance;
        if(balance >= price) {
            // Simulate the printing of a ticket.
            System.out.println("##################");
            System.out.println("# The BlueJ Line");
            System.out.println("# Ticket");
            System.out.println("# " + price + " cents.");
            System.out.println("##################");
            System.out.println();

            balance -= price;
        }
        else {
            System.out.printf("You still need to pay" + amountLeftToPay + " cents",
                              price - balance);
        }
    }
   
    /**
     * Return the money in the balance.
     * The balance is cleared.
     */
    public int refundBalance()
    {
        int amountToRefund;
        amountToRefund = balance;
        balance = 0;
        return amountToRefund;
    }
}
