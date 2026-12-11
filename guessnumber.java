import java.util.Random;
import java.util.Scanner;
//import javax.swing.JOptionPane;

public class guessnumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean playagain = true;

        while (playagain) {
            System.out.println("Choose a level, 1 = Easy(1-50), 2 = Medium(1-100), 3 =  Hard(1-1000)");

            int level = scanner.nextInt();
            int secretnumber = 0;
            int maxnumber;

            if(level == 1){
                secretnumber = random.nextInt(50) + 1;
                maxnumber = 50;
            }else if(level == 2){
                secretnumber = random.nextInt(100) + 1;
                maxnumber = 100; 
            }else {
                secretnumber = random.nextInt(1000) + 1;
                maxnumber = 1000;
            }
            
            int guesses = 0;
            boolean rightguess = false;

            System.out.println("Guess the number I am thinking of");

            while(!rightguess) {
                System.out.println("Your guess:");
                int guess;

                if(scanner.hasNextInt()) {
                    guess = scanner.nextInt();
                }else {
                    System.out.println("Write a number!");
                    scanner.next();
                    continue;
                }

                guesses++;

                if(guess < 1 || guess > maxnumber){
                    System.out.println("Number is not allowed!");

                }else if(guess < secretnumber){
                    System.out.println("My number is larger");
                }else if(guess > secretnumber){
                    System.out.println("My number is smaller");
                }else{
                    rightguess = true; 
                    System.out.println("Correct! You got it in" +" "+ guesses +" " + "guesses");
                }
            }

            System.out.println("Do you want to play again? (J/N):");
            String answer = scanner.next();
            playagain = answer.equalsIgnoreCase("J");
        }

        System.out.println("Thank you for playing");
        scanner.close();
    }
}
