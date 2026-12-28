import java.util.*;
public class restaurant{
    public static void main(String[] args){
        Scanner details = new Scanner(System.in);
        System.out.println("Enter the name of the restaurant:");
        String restaurantName = details.nextLine();
        System.out.println("Your restaurant is" + restaurantName);
        System.out.println("Enter total bill amount");
        float billamount = details.nextFloat();
        System.out.println("Enter the tip percentage");
        float tippercentage = details.nextFloat();
        float tipamount = (billamount * tippercentage) / 100;
        System.out.println("Tip amount is: " + tipamount);
        System.out.println("Total amount to be paid is: " + (billamount + tipamount));
        System.out.println("Enter the number of people to split the bill:");
        int numberOfPeople = details.nextInt();
        float amountPerPerson = (billamount + tipamount) / numberOfPeople;
        System.out.println("Amount per person is: " + amountPerPerson);
    }
}    