import java.util.Scanner;

/**
 * Program Description
 * Creating a program that asks for user input to convert
 * temperatures in Fahrenheit to Celcius and vice versa
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/25/2025
 */

public class Temperature{  //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        //create vars for inputTemp, output (num with decimal), and char inputUnit
        double inputTemp;
        double output;
        char inputUnit;
        String again;
        //create Scanner object to read in keyboard
        Scanner keyboard = new Scanner(System.in);
        do{  ////create working program and then put in do-while
            //Enter msg to user something like, Enter a whole number, a space, 
            //  and C or F (ie 100 F converts to Cels");
            System.out.println("Enter a whole number, a space, and C or F.");
            //get inputTemp
            inputTemp = keyboard.nextDouble();
            inputUnit = keyboard.next().toUpperCase().charAt(0);
            ////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            ////If a user is in the while pit, tell them want you want to get
            ////them out by entering 'C' OR 'F'.  Grab the char, just like above
            ////before the while pit. 
            while (!(inputUnit == 'C' || inputUnit == 'F')) {
                System.out.println("Enter C or F:");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }
            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            if (inputUnit == 'F') {
                output = (inputTemp - 32) * (5.0 / 9.0);
                System.out.printf("%.1f %c = %.1f C%n", inputTemp, inputUnit, output);
            }
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            else {
                output = (inputTemp * (9.0 / 5.0)) + 32;
                System.out.printf("%.1f %c = %.1f F%n", inputTemp, inputUnit, output);
            }
            //Now you can will need to collect input for the do-while part
            //Message to user to enter yes to calculate another temp.
            System.out.print("Calculate another tempurature? (y/n): ");
            again = keyboard.next();
        } while (again.toUpperCase().charAt(0) == 'Y'); 
    }//// end main ()
}//// end class