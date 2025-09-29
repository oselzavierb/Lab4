import java.util.Scanner;
/**
 * Program Description
 * Creating an application that reads a line of words and determines
 * if each word possesses the rule: "if you move the first letter to
 * the end of the word, and then spell the result backwards, you get
 * the original word"
 * 
 * @author Osel Belgica, oselzavierb@gmail.com
 * @version v1.0
 * @since 9/27/2025
 */

public class ReverseWord{ //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        //String for word, remaining, combined, and flipped
        String word, remaining, combined, flipped;
        //char for firstLetter
        char firstLetter;
        //Create Scanner object to get input
        Scanner keyboard = new Scanner(System.in);
        //do{  ////optional do while.  Get main program up and running and then the do while
        do {
            System.out.println("Enter words (type 'quit' to stop);");
        
            ////this program allows for adding all words with quit as last word
            ////you can get the first word using .next() and forcing .toLowerCase();
            word = keyboard.next().toLowerCase();
            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            ////for the word quit, since we don't want "quit' to work, think ! here
            while (!word.equals("quit")) {
            //on each pass through the while loop, clear combined and flipped 
            //(ie combined = "";)  NOTE-This is 2 "s without a space.
            combined = "";
            flipped = "";
            //get firstLetter
            firstLetter = word.charAt(0);
            //get remaining, think substring here
            remaining = word.substring(1);
            //set combined to remaining + firstLetter
            combined = remaining + firstLetter;
            //for loop to reverse combined and set to flipped.  Start with right most letter (char)
            for (int i = combined.length() - 1; i >= 0; i--) {
                    flipped += combined.charAt(i);
                    }
            //Test to see if flipped is same as word.  HINT-Since strings, must use equals()
            ////Print out <word> works
            if (flipped.equals(word)) {
                    System.out.println(word + " works");
                ////Print out <word> does not work
                } else {
                        System.out.println(word + " does not work");
                    }
                //get next word that while boolean will test (HINT-use same statement just before while loop)
                word = keyboard.next().toLowerCase();
            } ////end while
            ////Optional do while, print msg to process another line (ie type yes)
            System.out.print("type yes to process another line? ");
        } while (keyboard.next().equalsIgnoreCase("yes"));
    }////end main ()
}////end class