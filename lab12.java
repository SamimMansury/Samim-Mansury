import java.util.Scanner;

/**
 * Write a description of class lab12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class lab12
{
    public static void main (String[] args)
    {
    //int age;// declaring the variable
    // age = 18; // declaring the variable
    
    int age =18; // declarig and assigning
    
    //Scanner class
    
    Scanner input = new Scanner (System.in);
    System.out.println("Enter first Number: ");
    
    int firstNum= input.nextInt();
    
    System.out.println("Enter your second number");
    
    double secondNum= input.nextDouble();
    
    System.out.println("My first number is: "+ firstNum);
    System.out.println("MY second number is: "+ secondNum);
    
    
    //Ternery Operator
    
    
    String isValid=(age>=18 ? "Driving is allowed" : "Driving is not allowed");
    System.out.println(isValid);
    
    }
}