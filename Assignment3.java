
/**
 * This program can calculus personal budget of user.
 *
 * My Tu Le
 * 5 February 2026
 */

/*Import Scanner class: get inputs from user*/
import java.util.Scanner;

public class Assignment3
{
    public static void main(String[]args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        /* Read the user's inputs*/
        System.out.println("Name: ");
        String name = keyboard.nextLine();
        
        System.out.println("Monthly income: ");
        double monthlyIncome = keyboard.nextDouble();
        
        System.out.println("Monthly rent: ");
        int monthlyRent = keyboard.nextInt();
        
        System.out.println("Monthly grocery expense: ");
        double monthlyGroceryCost = keyboard.nextDouble();
        
        System.out.println("Monthly transportation cost: ");
        double monthlyTransportationCost = keyboard.nextDouble();
        
        /*Calculus personal budget of user*/
        double totalExpense = monthlyRent + monthlyGroceryCost + monthlyTransportationCost;
        double remainingBudget = monthlyIncome - totalExpense;
        
        /*Print a summary of the user's budget*/
        System.out.println("Hello, " + name +"!");
        System.out.printf("Your total monthly expenses are: $%.2f", totalExpense);
        System.out.printf("\nYour remaining budget after expenses is: $%.2f", remainingBudget);
    }
}