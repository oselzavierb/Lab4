import java.util.Random;

/**
 * Program Description
 * Create a program that generates 3 random integers from 0 - 999 and assigns to int variables.
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/28/2025
 */
public class BarChart{ //Remove _Starter.
    public static void main (String[] args) {
        ////vars section
        //int vars for first, second, third
        int first, second, third;
        ////generate and assign random numbers section
        //Create a Random object (ie generator)
        Random generator = new Random();
        //Use generator to create a random number btw 0 and 999 and assign to first.  Do the same for second and third
        first = generator.nextInt(1000);
        second = generator.nextInt(1000);
        third = generator.nextInt(1000);
        ////Print out numbers
        //Message to print out something like, Number 1 is: XXX. Do the same for Number 2 and 3
        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);
        //Print blank line
        System.out.println();
        ////Bar Chart Section
        //Print out NUMBER BAR CHART as a header
        System.out.println("NUMBER BAR CHART");        
        ////first stars
        //Print out "Number 1: " without a line break
        System.out.print("Number 1: ");
        //if (first<100)
        if (first < 100) {
            //Print out "<100 no stars"
            System.out.print("<100 no stars");
        }
        else {
            for (int i = 0; i < first / 100; i++) {
                System.out.print("*");
            }
        }
        System.out.println();
        ////second stars
        //Print out "Number 2: " without a line break
        System.out.print("Number 2: ");
        //if (second<100)
        if (second < 100) {
            //Print out "<100 no stars"
            System.out.print("<100 no stars");
        }
        else {
            for (int i = 0; i < second / 100; i++) {
                System.out.print("*");
            }
        }
        System.out.println();
        ////third stars
        //Print out "Number 3: " without a line break
        System.out.print("Number 3: ");
        //if (third<100)
        if (third < 100) {
            //Print out "<100 no stars"
            System.out.print("<100 no stars");
        }
        else {
            for (int i = 0; i < third / 100; i++) {
                System.out.print("*");
            }
        }
        //Print line to get to a new line
        System.out.println();
    }////end main ()
}////end class