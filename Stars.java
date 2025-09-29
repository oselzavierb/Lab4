import java.util.Scanner;

/**
 * Program Description
 * Creating a program that creates a diamond with the input of the width.
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/28/2025
 */

public class Stars{ //Remove _Starter.
    public static void main (String args[]){
        ////vars section
        //int for width (largest width of stars), line, spaces, and stars
        int width, line, spaces, stars;
        //Scanner to get user input, something like "Enter max width for stars"
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();
        //test to see if width is even (width%2==0).  If true increment width by 1.  Ensures width is an odd number
        if (width % 2 == 0) {
            width++;
        }
        
        int half = (width + 1) / 2;
        ////top half section
        for (line = 1, spaces = 1; line <= half; line++, spaces++) { ////how many lines should be based on width
            for (int i = 1; i <= half - line; i++) {  //this is for spaces
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {  //this is for stars
                System.out.print("*");
            }
            System.out.println("");  //this gets to next line
        }

        ////bottom half
        for (line = half - 1, spaces = 1; line > 0; line--, spaces++) {  //lines start one less than largest line in top half, go down, based on width
            for (int i = 1; i <= half - line; i++) {  //this is for spaces
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {  //this is for stars
                System.out.print("*");
            }
            System.out.println("");  //this gets to next line
        }
    }  ////end main()
} ////end class