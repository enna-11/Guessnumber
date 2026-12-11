import java.util.Random;
import javax.swing.JOptionPane;

public class guessnumber {
    public static void main(String[] args) {
        Random random = new Random();

        boolean playagain = true;

        while (playagain) {
            String levelinput = JOptionPane.showInputDialog("Choose a level, 1 = Easy(1-50), 2 = Medium(1-100), 3 =  Hard(1-1000)");

            int level = Integer.parseInt(levelinput);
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

            while(!rightguess) {
                String guessInput = JOptionPane.showInputDialog("Guess the number I am thinking of");

                if(guessInput == null){
                    System.exit(0);
                }

                int guess = Integer.parseInt(guessInput);

                guesses++;

                if(guess < 1 || guess > maxnumber){
                    JOptionPane.showMessageDialog(null, "Number is not allowed!");
                    guesses --;
                    continue;

                }else if(guess < secretnumber){
                    JOptionPane.showMessageDialog(null, "My number is larger");
                }else if(guess > secretnumber){
                    JOptionPane.showMessageDialog(null, "My number is smaller");
                }else{
                    rightguess = true; 
                    JOptionPane.showMessageDialog(null, "Correct! You got it in" +" "+ guesses +" " + "guesses");
                }
            }
           
            int answer =JOptionPane.showConfirmDialog(null, "Do you want to play again?", "Play again?", JOptionPane.YES_NO_OPTION);
            playagain = (answer == JOptionPane.YES_OPTION);
        }

        System.out.println("Thank you for playing");
       
    }
}
