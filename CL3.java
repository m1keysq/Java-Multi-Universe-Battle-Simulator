import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class CL3{
  // TODO: IMPLEMENT main() METHOD LOGIC TO CREATE A GAME AND INTERACT WITH THE USER
  public static void main(String[] args) {
    boolean closeGame = false;
    // Allows game to gracefully exit
    while (!closeGame) {
      boolean gameOver = false;
      // Allows user to return to the setup menu
      while (!gameOver) {
        // Create the game object
        Game game1 = new Game();
        // This launches the setup menu and creates the character objects
        game1.setupGame();
        game1.extendedMainMenu();
        // One player mode
        if (game1.gameMode.equals("1")) {
          game1.playOptionOne();
          // Two player mode
        } else if (game1.gameMode.equals("2")) {
          game1.playOptionTwo();
          // Recursive Battle
        } else if (game1.gameMode.equals("3")) {
          game1.playOptionThree();
          // New Play Mode Option - Stormfall - The Wild Realms
        } else if (game1.gameMode.equals("4")) {
          game1.playOptionFour();
          // Change Universe
        } else if (game1.gameMode.equals("5")) {
          continue;
          // Credits
        } else if (game1.gameMode.equals("6")) {
          game1.playOptionSix();
          // Exit game
        } else {
          System.out.println("Goodbye!");
          gameOver = true;
          closeGame = true;
        }

      }
    }
    
  }

  // TODO: Implement any additional methods as needed for CL3 logic.
}