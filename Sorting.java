import java.util.Scanner;

/**
 * This program asks the user to input 3 non-negative integers (none of
 * which are identical) to be sorted into ascending order
 * 1) Create a scanner to get user input
 * 2) Assign input to three separate int vars
 * 3) Compares the numbers and sorts them into low, medium, and high
 * 4) Print the numbers in ascending order
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 09/20/25
 */
public class Sorting {
    public static void main (String[] args){
        int n1, n2, n3, low, med, high;
        
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter 3 integers to sort: ");
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();

        if ((n1<=n2) && (n1<=n3)) { //n1 is sallest
            low = n1;
            if (n2 <= n3) {
                med = n2;
                high = n3;
            } else {
                med = n3;
                high = n2;
            }
        } else if (n2<=n3) { //n2 is smallest
            low = n2;
            if (n1 <= n3) { 
                med = n1;
                high = n3;
            } else {
                med = n3;
                high = n1;
            }
        } else { //n3 is smallest
            low = n3;
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } else {
                med = n2;
                high = n1;
            }
        }
        System.out.println("The inputs sorted smallest to " + 
            "largest are: " + low + ", " + med + ", " + high);
    }
}
