import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class SimpleLoginValidation {
    public static void main(String[] args) {
        String setusername = "Ahmad Ali";
        String setpass = "12345";

        Scanner input = new Scanner(System.in);

        
        
        System.out.println("Please enter your username: ");
        String username = input.nextLine();
        
        System.out.println("Please enter the password: ");
        String pass = input.nextLine();

        if (!username.equals(setusername)){
            System.out.println("Error: Invalid Username.");
        }
        else if (!pass.equals(setpass)){
            System.out.println("Error: Password does not match.");
        }
        else{
            SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
            String time = formatter.format(new Date());

            System.out.println("Welcome "+ setusername +". "+"The time now is "+ time);
        }
    }
}
