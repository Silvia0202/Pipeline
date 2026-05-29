
import java.util.Scanner;

/**
 *
 * @author Silvia Camila Ortiz Alvarez
 */
// This program calculates the area of a circle based on user input for the radius
public class CircleArea {

    
    public static void main(String[] args) {
      
    
    // ********* Problem 2: Circle Area Problem ***********
    
   
    //  Declare double constant PI to hold 3.14
    final double piConstant = 3.14; //constant for number pi


    //  Declare a double variable to store radius
    double circleRadius;  //variable to store the radius

    //  Declare a double variable to store area  
    double circleArea; //varibale to store area

    // Prompt the user to enter radius. 
    Scanner userInput = new Scanner(System.in); 
    System.out.println("Enter circle radius: ");

    // Input radius and store it in variable
    circleRadius = userInput.nextDouble();

    // The area is calculated using the formula: Area = π * r^2
    circleArea = piConstant * circleRadius * circleRadius;

    // Output the circle's radius and area values in user-friendly fashion
    System.out.printf("Radius: %.2f\n", circleRadius);
    System.out.printf("Area: %.2f\n", circleArea);

    // ********* End of Circle Area Problem code area ***********

    //close the userinput
    userInput.close();  
    }
    
} 
