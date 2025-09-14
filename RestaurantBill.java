import java.util.Scanner;
/**
 * Program asks user to input meal amount in $ and then outputs tax, tip and 
 * total bill
 *
 * @author Yurii Shyba
 * @version v1.0
 * @since 9/13/2025
 */
public class RestaurantBill
{
    public static void main(String[] args) {
        final double TAX_RATE = 0.0675;
        final double TIP_RATE = 0.20;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter meal amount: $");
        double mealCharge = input.nextDouble();

        double tax = mealCharge * TAX_RATE;
        double totalWithTax = mealCharge + tax;
        double tip = totalWithTax * TIP_RATE;
        double totalBill = totalWithTax + tip;

        System.out.printf("The tax is: $%,.2f\n", tax);
        System.out.printf("The tip is: $%,.2f\n", tip);
        System.out.printf("The meal cost with tax and tip is: $%,.2f\n", totalBill);
    }
}