import java.util.Scanner;
import java.util.Random;
public class AddFourNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Random rand = new Random();

        int num1 = rand.nextInt(100);
        int num2 = rand.nextInt(100);
        int num3 = rand.nextInt(100);
        int num4 = rand.nextInt(100);

        int sum = num1 + num2 + num3 + num4;

        System.out.println("What is "+num1+" + "+num2+" + "+num3+ " + "+num4+"?");
        int user = input.nextInt();
        
        if (user == sum){
            System.out.print("Well done, you are correct!");
        }
        else{
            System.out.print("Nicee try, the sum should be "+sum);
        }
        
    }
}
