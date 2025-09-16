import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int computer = (int)(Math.random()*3);

        System.out.println("Enter rock (0), paper (1), scissor (2)");
        int user = input.nextInt();

        if (computer == 0 && user == 1)
        System.out.print("The computer is rock. You are paper. You win.");

        if (computer == 0 && user == 2)
        System.out.print("The computer is rock. You are scissor. You lose.");

        if (computer == 0 && user == 0)
        System.out.print("The computer is rock. You are rock. It is a draw.");

        if (computer == 1 && user == 0)
        System.out.print("The computer is paper. You are rock. You lose.");

        if (computer == 1 && user == 1)
        System.out.print("The computer is paper. You are paper. It is a draw");

        if (computer == 1 && user == 2)
        System.out.print("The computer is paper. You are scissor. You win");
        

        if (computer == 2 && user == 0)
        System.out.print("The computer is scissor. You are rock. You win.");
        
        if (computer == 2 && user == 1)
        System.out.print("The computer is scissor. You are paper. You lose.");

        if (computer == 2 && user == 2)
        System.out.print("The computer is scissor. You are scissor. It is a draw.");
        
    }
}
