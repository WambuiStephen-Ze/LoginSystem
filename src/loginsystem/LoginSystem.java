//packages
package loginsystem;

//imported libraries
import java.io.Console;
import java.util.Scanner;

/**
 *
 * @author Wambui Stephen Gathwe
 */
public class LoginSystem {

    //main function
    public static void main(String[] args) {
        
        //Credential declaration and initialization
        String cUsername = "StephenG";
        String cPassword = "12345678";
        
        //Scanner for user input
        Scanner login = new Scanner(System.in);
        
        //console object for hiing password
        Console console = System.console();
        
        //validating console availability
        if (console == null) {
        System.out.print("Empty");
        return;
        }
        //for loop to ensure only 3 login attempts per user
        for (int attempts = 1; attempts <= 3; attempts++) {
            
            //Requesting user to enter username
            System.out.println("Enter Your Username: ");
            String username = login.nextLine();
            
            //prompting user to enter password hence masked
            char[] passwordArray = console.readPassword("Enter Password: ");
            String password = new String(passwordArray);
            
            //credential validation
            if (username.equals(cUsername) && password.equals(cPassword)) {
                
                //Successful login notification
                System.out.println("Login Successful. Welcome!" + username);
                break;
                
            } else {
                //incorect login alert
                System.out.println("Incorrect Usernam or password");
                
                //remaining attempts alert
                int remainingAttempts = 3 - attempts;
                System.out.println("Remaining attempts " + remainingAttempts);
                
                //too much attempt lock
                if (attempts == 3) {
                    System.out.println("Account locked. Too much attempts");
                }
            }
        } 
        //closing login
        login.close();
    }
    
}
