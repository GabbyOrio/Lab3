import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input three exam scores, which will be used to
 * compute their average score and the corresponding letter grade
 * 1) Create a scanner to get user input
 * 2) Prompt the user to enter three exam scores
 * 3) Assign user input to int vars
 * 4) Calculate the average and assign it to a double var
 * 5) Determine what letter grade the average is
 * 6) Print the user's average and corresponding letter grade
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 09/20/25
 */
public class ProbChall4 {
    public static void main (String[] args){
        int exam1, exam2, exam3;
        double avg;
        char grade;

        Scanner keyboard = new Scanner(System.in);
        
        // User input
        System.out.print("Enter Exam 1: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter Exam 2: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter Exam 3: ");
        exam3 = keyboard.nextInt();
        
        // Computes average of 3 exam scores
        avg = (exam1 + exam2 + exam3)/3.0;
        
        // Assigns letter grade to the average score
        if (avg >= 90.0) {
            grade = 'A';
        } else if (avg >= 80.0) {
            grade = 'B';
        } else if (avg >= 70.0) {
            grade = 'C';
        } else if (avg >= 60.0) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.printf("With an avg score of %.1f,\nYour grade is: %c\n", avg, grade);
    }
}
