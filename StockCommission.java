import java.util.Scanner;
/**
 * The program asks user for the number of shares purchased, price per share
 * and outputs total cost of shares, commission and total cost.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StockCommission
{
    public static void main(String[] args) {
        final double COMMISSION_RATE = 0.02;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of shares purchased: ");
        int shares = input.nextInt();

        System.out.print("Enter price per share: $");
        double pricePerShare = input.nextDouble();

        double stockCost = shares * pricePerShare;
        double commission = stockCost * COMMISSION_RATE;
        double totalCost = stockCost + commission;

        System.out.println("Total cost of shares are: $" + stockCost);
        System.out.println("Commission cost is: $" + commission);
        System.out.println("Total Cost is: $" + totalCost);
    }
}