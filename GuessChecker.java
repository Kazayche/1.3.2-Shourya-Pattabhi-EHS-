
import java.util.Scanner;
 
public class GuessChecker
{
  static Scanner sc = new Scanner(System.in);
	public static void main(String[] args)
	{
    int hits = 0;
    
    // Generate a random number
    int targetNumber = getRandomNumber();
    System.out.println(targetNumber); 
    
    // Break the random number into four variables.
    int r1 = targetNumber / 1000;
    int r2 = targetNumber / 100 % 10;
    int r3 = targetNumber / 10 % 10;
    int r4 = targetNumber % 10;
    
    // Get the user's guess
    int guess = getGuess();
    System.out.println(guess);   
    
    // Break the user's guess into four variables.
    int g1 = guess / 1000;
    int g2 = guess / 100 % 10;
    int g3 = guess / 10 % 10;
    int g4 = guess % 10;
    
    if (g1 == r1) {
        hits = hits + 1;
    }
    if (g2 == r2) {
        hits = hits + 1;
    }
    if (g3 == r3) {
        hits = hits + 1;
    }
    if (g4 == r4) {
        hits = hits + 1;
    }
    
    System.out.println(hits);
    
    // close Scanner when done
    sc.close();
	}
 
  // Creates a new random 4 digit code 1000-9999.
  public static int getRandomNumber() 
  { 
		int target = (int) (Math.random() * 9000 + 1000);
    return target;
  }
  
  // Prompts the user for a guess and repeats until valid guess is made.
  public static int getGuess()
  { 
    int userGuess = 0;
    boolean validGuess = false;
    
    while (!validGuess) //basically saying until the user guess is wrong it will run the below code
    {
      System.out.print("Guess a 4-digit number from 1000 to 9999 with no duplicate digits: ");
      userGuess = sc.nextInt();
      if (userGuess >= 1000) 
        validGuess = true;
    }
    return userGuess;
  }
}
