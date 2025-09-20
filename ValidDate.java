import java.util.Scanner;

/**
 * The ValidDate program validates a date entered by the user in mm/dd/yyyy format. 
 * It checks whether the month is between 1 and 12, if the day is valid for the given month, 
 * and checks for leap years in February. If the date is invalid, it provides the reason.
 * Steps:
 * 1) Creates a scanner to get user input
 * 2) Prompts the user to enter a date in mm/dd/yyyy format
 * 3) Splits the input using '/' as a delimiter to extract the month, day, and year
 * 4) Validates the date based on month and leap year rules
 * 5) Outputs whether the date is valid or not with a corresponding message.
 * 
 * @author Gabby Orio, gorio@student.sdccd.edu
 * @version v1.0
 * @since 09/20/25
 */

public class ValidDate {
    public static void main (String[] args){
        int day, month, year;
        String temp, output;
        
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");
        
        output = "";
        
        // Input
        System.out.print("Enter a date in mm/dd/yyyy format: ");
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1); 
        year = Integer.parseInt(temp);

        boolean isValid = false;
        
        // Section 1, day is less than 1
        if (day < 1) {
            output = "Cannot have less than 1 day in any month.";
        // Section 2, day is larger than 31
        } else if (day > 31) {
            output = "Cannot have more than 31 days in any month.";
        // Section 3, btw 1 and 31 days
        } else {  
            switch(month){
                // Cases for all 31 day months
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                        isValid = true;
                        break;
                
                // Cases for all 30 day months
                case 4:
                case 6:
                case 9:
                case 11:
                        if(day <= 30) {
                            isValid = true;
                        } else {
                            output = "Cannot have 31 days in this month.";
                            break;
                        }  
                // This is February
                case 2: 
                        boolean isLeapYear = false;
                        if (year%400==0 || (year%4==0 &&!(year%100==0))) {
                            isLeapYear = true;
                        }
                        if (isLeapYear){
                            if(day <=29) {
                                isValid = true;
                            } else {
                                output = "Cannot have more than 29 days in" + 
                                    " a leap year.";
                            }
                        } else {  //non-leap year
                            if(day <= 28) {
                                isValid = true;
                            } else {
                                output = "Cannot have 29 or more days in" + 
                                    " a non-leap year.";
                            }
                        }
                        break;
                
                default: // Month is invalid
                    output = "Months must be 1 to 12.";
                    break;
            }
        }
        
        // Output section using isValid flag
        if (isValid) {
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        } else {
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. "
                + output);
        }
    }
}
