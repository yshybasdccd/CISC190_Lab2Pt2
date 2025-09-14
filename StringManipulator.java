import java.util.Scanner;

/**
 * 1) User enters a city name
 * 2) The program gives output of # of chars, city name in upper and lower cases
 * and a first character of the city name.
 *
 * @author Yurii Shyba
 * @version v1.0
 * @since 9/13/2025
 */
public class StringManipulator
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a city: ");
        String city = input.nextLine();

        System.out.println("The city entered has: " + city.length() + " chars");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
    }
}