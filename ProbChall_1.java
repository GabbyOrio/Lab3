import java.util.Scanner;

/**
 * ProbChall_1 asks the user to enter a number between 1 and 3 (inclusive) to
 * be converted into Roman numerals
 * 1) Create a scanner to get user input
 * 2) Prompt the user to enter a number between 1 and 3
 * 3) Assign user input to an int variable
 * 4) Use a switch statement to convert the number to a Roman numeral
 * 5) Handle invalid input with a default case
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 09/20/25
 */
public class ProbChall_1 {
    public static void main (String[] args){
        int num;
        
        Scanner keyboard = new Scanner(System.in);
        
        // User input
        System.out.print("Enter a number between 1 and 3: ");
        num = keyboard.nextInt();
        
        switch(num){
            case 1:
            System.out.println("1 converted to Roman numeral is I");
            break;
             
            case 2:
            System.out.println("2 converted to Roman numeral is II");
            break;
            
            case 3:
            System.out.println("3 converted to Roman numeral is III");
            break;
            
            default: // Handles invalid inputs
            System.out.println(num + " was not a valid number, must be btw 1 and 3");
            break;
        }
    }
}
