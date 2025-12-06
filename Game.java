import java.io.File;
import java.util.Scanner;
import java.util.Random;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------

public class Game {
	// TODO: Attributes
	File file;
	int numCharacters;
	Character[] characters = new Character[0];
	Character playerOne;
	Character playerTwo;

	Scanner inputScanner = new Scanner(System.in);
	Random random = new Random();

	int characterChoice = 0;
	int randomCharacterOneIndex = 0;
	int randomCharacterTwoIndex = 0;
	int roundCounter = 1;

	// Variables used in the Extended Menu()
	String gameMode = "";
	boolean invalidMode = true;
	String mode1 = "1";
	String mode2 = "2";
	String mode3 = "3";
	String mode4 = "4";
	String mode5 = "5";
	String mode6 = "6";
	String mode7 = "7";

	String playerOneName = "";
	String playerTwoName = "";
	int[] playerNumber = {1, 2};
	int[] playerChoice = new int[2];

	// Variables used in 1 Player Mode
	boolean invalidOpponentOption = true;
	boolean invalidDifficultyLevel = true;

	// Variables used in selecting 2 Player Mode
	boolean isRound = true;

	// Variables used in during battleRound
	boolean isBattling = true;
    boolean invalidBattleOption = true;
    boolean invalidBattleOption2 = true;
    boolean isPlayerOne = true;
    boolean isPlayerTwo = true;

    // Variable for Error Message
    String errorMessage = "I'm sorry, that is an invalid option. Please select a number listed.";

	// Default Constructor - DO NOT MODIFY
	public Game() {};

	// TODO: Implement setupGame() - DO NOT MODIFY METHOD HEADER
	public void setupGame() {
		System.out.println("\nWelcome to the Battle Simulator!");
		System.out.println("Which universe would you like to battle in?");
		System.out.println("1. Pokemon");
		System.out.println("2. Star Wars");
		System.out.println("3. Marvel");
		System.out.println("4. DC");
		Scanner setupScanner = new Scanner(System.in);
		boolean invalidOption = true;
		int universe = 0;
		String filename = "";
		while (invalidOption) {
			try {
				universe = setupScanner.nextInt();
				setupScanner.nextLine();
				if (universe >= 1 && universe <= 4) {
					invalidOption = false;
				} else {
					System.out.println("Please select a number between 1 and 4");
				}
			} catch (Exception e) {
				System.out.println("Please enter a valid number.");
				setupScanner.next();
			}
		}
		if (universe == 1) {
			filename = "pokemon.txt";
		} else if (universe == 2) {
			filename = "starwars.txt";
		} else if (universe == 3) {
			filename = "marvel.txt";
		} else {
			filename = "dc.txt";
		}

		// These three lines must be included in this method as the last lines. DO NOT DELETE THEM. IF YOU CHOOSE TO CONSOLIDATE THEM INTO A SINGLE METHOD, MODIFY AS NEEDED.
		this.file = new File(filename); // replace TODO with the correct filename based on the user's selection
	    this.countCharactersInFile(); 
	    this.readCharacters();
	}

	/** TODO: Implement countCharactersInFile() - DO NOT MODIFY METHOD HEADER
  	 ** ALTERNATIVELY, YOU CAN CONSOLIDATE BOTH readCharacters() and countCharactersInFile() methods into a single method. You may also choose
  	 ** to use a LinkedList instead of an array. This modification is optional. If you choose to do this, then you may modify the method header
  	 ** as needed. 
  	**/
	private void countCharactersInFile() {
		try {
			Scanner fileScanner = new Scanner(this.file);

			while (fileScanner.hasNextLine()) {
				this.numCharacters += 1;
				fileScanner.nextLine();
			}
			fileScanner.close();
		} catch (FileNotFoundException e) {
			System.out.println("File not found: " + e.getMessage());
		}
	}

	/** TODO: Implement readCharacters() - DO NOT MODIFY METHOD HEADER
  	 ** ALTERNATIVELY, YOU CAN CONSOLIDATE BOTH readCharacters() and countCharactersInFile() methods into a single method. You may also choose
  	 ** to use a LinkedList instead of an array. This modification is optional. If you choose to do this, then you may modify the method header
  	 ** as needed. 
  	**/
	private void readCharacters() {
		try {
			Scanner fileScanner = new Scanner(this.file);
			Character[] newCharacters = new Character[this.numCharacters];
			String name = "";
			int maxHp = 0;
			int attack = 0;
			int defense = 0;
			int index = 0;
			while (fileScanner.hasNextLine()) {
				name = fileScanner.next();
				maxHp = fileScanner.nextInt();
				attack = fileScanner.nextInt();
				defense = fileScanner.nextInt();
				newCharacters[index++] = new Character(name, maxHp, attack, defense);
			}
			fileScanner.close();
			this.characters = newCharacters;
		} catch (FileNotFoundException e) {
			System.out.println("File not found: " + e.getMessage()); 
		}
	}
	

	// TODO: Implement playOptionOne() - DO NOT MODIFY METHOD HEADER
	public void playOptionOne() {
		System.out.print("Please select your difficulty level:\n1.) Easy\n2.) Medium\n");
		Scanner levelScanner = new Scanner(System.in);
		int difficultyLevel = 0;
		while (invalidDifficultyLevel) {
			try {
				difficultyLevel = levelScanner.nextInt();
				levelScanner.nextLine();
				if (difficultyLevel >= 1 && difficultyLevel <= 2) {
					invalidDifficultyLevel = false;
				} else {
					System.out.println("Please select 1 or 2");
				}
			} catch (Exception e) {
				System.out.println("Please enter a valid number.");
				levelScanner.next();
			}
		}
		System.out.println("Please select your character to start!\nInput the number for the character you want:");
		this.characterMenu();
		this.selectCharacter(0);
		System.out.println("You selected: " + this.playerOne);
		this.randomPlayerCharacter(playerNumber[1]);
		this.playerTwo = this.characters[randomCharacterTwoIndex];
		System.out.println("You will be battling: " + this.playerTwo);
		System.out.println("\nGame ready. Let's start!");

		// Keep battling until someone wins or forfeits
		while (isBattling) {

			// Variables initialized for use in battle in Player 1 Mode
			String battleRound = "--- Round " + roundCounter + " ---";
			System.out.println(battleRound);
			System.out.println("You: " + this.playerOne);
			System.out.println("Opponent: " + this.playerTwo);
			System.out.println("Your turn. What would you like to do?\n1. Attack\n2. Heal\n3. Forfeit Game");

			//  Player one logic in Player 1 Mode
			while (isPlayerOne) {

				// Keeps checking that the user input is valid
				while (invalidBattleOption) {
					String battleOption = inputScanner.nextLine();
					if (battleOption.equals(mode1) || battleOption.equals(mode2) || battleOption.equals(mode3)) {
						invalidBattleOption = false;
						// Attack
						if (battleOption.equals(mode1)) {
							playerOne.attack(this.playerTwo);
							isPlayerOne = false;
							isPlayerTwo = true;
							if (this.playerTwo.currHp <= 0) {
    						System.out.println("Yay! " + this.playerOne.name + " has won! Exiting to main menu...");
    						invalidBattleOption = false;
   							isPlayerOne = false;
   							isPlayerTwo = false;
   							isBattling = false;
    					}
    				// Heal	
						} else if (battleOption.equals(mode2)) {
        				playerOne.heal(this.numCharacters);
        				isPlayerOne = false;
        				isPlayerTwo = true;
        				if (this.playerTwo.currHp <= 0) {
    						System.out.println("Yay! " + this.playerOne.name + " has won! Exiting to main menu...");
    						invalidBattleOption = false;
   							isPlayerOne = false;
   							isPlayerTwo = false;
   							isBattling = false;
    					}
    				// Forfeit
						} else {
							invalidBattleOption = false;
							isPlayerOne = false;
							isPlayerTwo = false;
							isBattling = false;
						}
					} else {
						System.out.println(errorMessage);
					}
				}
				invalidBattleOption = true;
			}

			// The Computer logic for Player 1 Mode
			while (isPlayerTwo) {
				
			if (difficultyLevel == 1) {
				System.out.println("It is now " + this.playerTwo.name + "'s turn.");
				int randomInt = random.nextInt(2);
				// Attack - Randomly selected
				if (randomInt == 0) {
					playerTwo.attack(this.playerOne);
						isPlayerTwo = false;
						isPlayerOne = true;
						if (this.playerOne.currHp == 0) {
    					System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
						isBattling = false;
					}
				// Heal - Randomly selected	
					} else if (randomInt == 1) {
    				playerTwo.heal(this.numCharacters);
    				isPlayerTwo = false;
    				isPlayerOne = true;
    				if (this.playerOne.currHp == 0) {
    					System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
						invalidBattleOption = false;
							isPlayerOne = false;
							isPlayerTwo = false;
							isBattling = false;
					}
				}
			} else {
				int move = playerTwo.calculateBestMove(this.playerOne);
				System.out.println("It is now " + this.playerTwo.name + "'s turn.");
				if (move == 1) {
					playerTwo.attack(this.playerOne);
					isPlayerTwo = false;
					isPlayerOne = true;
					if (this.playerOne.currHp == 0) {
					System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
					isBattling = false;
				}
			// Heal - Randomly selected	
				} else if (move == 2) {
					playerTwo.heal(this.numCharacters);
					// p2CharacterStats[0] += healAmount;
					isPlayerTwo = false;
					isPlayerOne = true;
					if (this.playerOne.currHp == 0) {
						System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
						invalidBattleOption = false;
						isPlayerOne = false;
						isPlayerTwo = false;
						isBattling = false;
					}
				}
			}

			} // End of isPlayerTwo while loop
		roundCounter += 1;
		}
	}
	
	
	// TODO: Implement playOptionTwo() - DO NOT MODIFY METHOD HEADER
	public void playOptionTwo() {
		System.out.print("Enter player one's name: ");
		playerOneName = inputScanner.nextLine();
		System.out.print("Enter player two's name: ");
		playerTwoName = inputScanner.nextLine();

		// Select and generate Player 1 Character
		System.out.println("\n" + playerOneName + " please select your character to start!\nInput the number for the character you want:\n");
		this.characterMenu();
		this.selectCharacter(0);

		// Select and generate Player 2 Character	
		System.out.println(playerTwoName + " please select your character to start!\nInput the number for the character you want:\n");
		this.selectCharacter(1);

		// Print out the Battle Characters
		System.out.print("\nYou selected: " + this.playerTwo);
		System.out.println("\n" + playerOneName + " selected: " + this.playerOne);
		System.out.println("Game ready. Let's start!\n");

		// Keep battling until someone wins or forfeits
		while (isBattling) {
		// Build the Battle Menu
			String battleRound = "--- Round " + roundCounter + " ---";
			System.out.println(battleRound);
			System.out.println(playerOneName + ": " + this.playerOne);
			System.out.println(playerTwoName + ": " + this.playerTwo);
    		isRound = true;
	    	
	    	// Keeps track of the round to display the round information
	    	while (isRound) {
	    		// Player 1 logic in Player 2 Mode
   				while (isPlayerOne) {
					System.out.println(playerOneName + "'s turn. What would you like to do?\n1. Attack\n2. Heal\n3. Forfeit Game");
	   				
	   				while (invalidBattleOption) {
	   					String battleOption = inputScanner.nextLine();
	   					if (battleOption.equals(mode1) || battleOption.equals(mode2) || battleOption.equals(mode3)) {
	   						invalidBattleOption = false;
	   						// Attack
	   						if (battleOption.equals(mode1)) {
	   							playerOne.attack(this.playerTwo);
	   							isPlayerOne = false;
	   							isPlayerTwo = true;
	   							if (this.playerTwo.currHp <= 0) {
		    						System.out.println(playerTwoName + " has lost. Congratulations " + playerOneName + "!");
		    						invalidBattleOption = false;
		   							isPlayerOne = false;
		   							isPlayerTwo = false;
		   							isRound = false;
		   							isBattling = false;
		    					}
		    				// Heal	
	   						} else if (battleOption.equals(mode2)) {
		        				playerOne.heal(this.numCharacters);
		        				isPlayerOne = false;
		        				isPlayerTwo = true;
	        				if (this.playerTwo.currHp <= 0) {
		    						System.out.println(playerTwoName + " has lost. Congratulations " + playerOneName + "!");
		    						invalidBattleOption = false;
		   							isPlayerOne = false;
		   							isPlayerTwo = false;
		   							isRound = false;
		   							isBattling = false;
		    					}
		    				// Forfeit	
	   						} else {
	   							invalidBattleOption = false;
	   							isPlayerOne = false;
	   							isPlayerTwo = false;
	   							isRound = false;
	   							isBattling = false;
	   						}
	   					} else {
	   						System.out.println(errorMessage);
	   					}
	   				}
	   				invalidBattleOption = true;
   				} // End of isPlayerOne while loop

   				// Player 2 logic in Player 2 Mode
   				while (isPlayerTwo) {
   					System.out.println(playerTwoName + "'s turn. What would you like to do?\n1. Attack\n2. Heal\n3. Forfeit Game");

   					// Keep checking that Player 2 inputs a valid number
	   				while (invalidBattleOption2) {
	   					String battleOption2 = inputScanner.nextLine();
	   					if (battleOption2.equals(mode1) || battleOption2.equals(mode2) || battleOption2.equals(mode3)) {
	   						invalidBattleOption2 = false;
	   						// Attack
	   						if (battleOption2.equals(mode1)) {
	   							playerTwo.attack(this.playerOne);
	   							isPlayerTwo = false;
	   							isPlayerOne = true;
	   							isRound = false;
	   							if (this.playerOne.currHp <= 0) {
		    						System.out.println(playerOneName + " has lost. Congratulations " + playerTwoName + "!");
		    						invalidBattleOption2 = false;
		   							isPlayerOne = false;
		   							isPlayerTwo = false;
		   							isRound = false;
		   							isBattling = false;
		    					}
		    				// Heal	
	   						} else if (battleOption2.equals(mode2)) {
		        				playerTwo.heal(this.numCharacters);
		        				isPlayerTwo = false;
		        				isPlayerOne = true;
		        				isRound = false;
		        				if (this.playerOne.currHp <= 0) {
		    						System.out.println(playerOneName + " has lost. Congratulations " + playerTwoName + "!");
		    						invalidBattleOption2 = false;
		   							isPlayerOne = false;
		   							isPlayerTwo = false;
		   							isRound = false;
		   							isBattling = false;
		    					}
		    				// Forfeit	
	   						} else {
	   							invalidBattleOption2 = false;
	   							isPlayerOne = false;
	   							isPlayerTwo = false;
	   							isRound = false;
	   							isBattling = false;
	   						}
	   					} else {
	   						System.out.println(errorMessage);
	   					}
	   				}
	   				invalidBattleOption2 = true;
   				} // End of isPlayerTwo while loop
   				roundCounter += 1;
	    	}
    	}
	}

	public void playOptionThree() {
		System.out.println("Game ready. Let's start!");
		this.randomPlayerCharacter(playerNumber[0]);
		this.playerOne = this.characters[randomCharacterOneIndex];
		System.out.println("Player 1 selected: " + this.playerOne);
		this.randomPlayerCharacter(playerNumber[1]);
		this.playerTwo = this.characters[randomCharacterTwoIndex];
		System.out.println("Player 2 selected: " + this.playerTwo);
		System.out.println("\nGame ready. Let's start!\n");
		int winner = playRecursively(5);
		if (winner == playerNumber[0]) {
			System.out.println("Player 1: " + this.playerOne.name + " has won the battle!");
		} else {
			System.out.println("Player 2: " + this.playerTwo.name + " has won the battle!");
		}
	}
	
	// TODO: Implement the new game mode logic
	// Implement this method as described in the instructions.
	// COME UP WITH YOUR OWN METHOD NAME, RETURN, AND PARAMETERS
	public void playOptionFour() {
		System.out.println("Stormfall has awakened. The volcanoes, the fog, the shifting winds, and the flares tear the heavens.\nThey move with purpose. I command none of them, outsider, yet they shape the realms we stand upon.\nStep forward, and watch how quickly it swallows you.");
		System.out.print("Choose your trial, outsider:\n1.) Mild Winds\n2.) Full Storm\n");
		Scanner levelScanner = new Scanner(System.in);
		int difficultyLevel = 0;
		while (invalidDifficultyLevel) {
			try {
				difficultyLevel = levelScanner.nextInt();
				levelScanner.nextLine();
				if (difficultyLevel >= 1 && difficultyLevel <= 2) {
					invalidDifficultyLevel = false;
				} else {
					System.out.println("The Realms do not recognize that choice. Choose a path the storm actually offers.");
				}
			} catch (Exception e) {
				System.out.println("The winds cannot read your words. Speak in numbers, outsider, or be lost in the fog.");
				levelScanner.next();
			}
		}
		System.out.println("Select the one who will face the Wild Realms beside you.\nSpeak in numbers the storm recognizes:");
		this.characterMenu();
		this.selectCharacter(0);
		System.out.println("Your champion rises: " + this.playerOne);
		this.randomPlayerCharacter(playerNumber[1]);
		this.playerTwo = this.characters[randomCharacterTwoIndex];
		System.out.println("Your challenger emerges: " + this.playerTwo);
		System.out.println("\nStand tall, outsider. The storm rises, and your battle begins now.");

		// Keep battling until someone wins or forfeits
		while (isBattling) {

			// Variables initialized for use in battle in Player 1 Mode
			String battleRound = "--- Round " + roundCounter + " ---";
			System.out.println(battleRound);
			System.out.println("You: " + this.playerOne);
			System.out.println("Opponent: " + this.playerTwo);
			System.out.println("Your turn. What would you like to do?\n1. Attack\n2. Heal\n3. Forfeit Game");

			//  Player one logic in Player 1 Mode
			while (isPlayerOne) {

				// Keeps checking that the user input is valid
				while (invalidBattleOption) {
					String battleOption = inputScanner.nextLine();
					if (battleOption.equals(mode1) || battleOption.equals(mode2) || battleOption.equals(mode3)) {
						invalidBattleOption = false;
						// Attack
						if (battleOption.equals(mode1)) {
							int randomAttackOption = random.nextInt(3);
							if (randomAttackOption == 0) {
								playerOne.attack(this.playerTwo);
							} else if (randomAttackOption == 1) {
								playerOne.eruptVolcano(this.numCharacters);
							}else {
								playerOne.blastOfWind(this.playerTwo);
							}
							isPlayerOne = false;
							isPlayerTwo = true;
							if (this.playerTwo.currHp <= 0) {
    						System.out.println("So it ends..." + this.playerTwo.name + " falls, and the Realms themselves bow to your strength, " + this.playerOne.name + ".\nCarry this victory with honor. Few ever force the storm to witness thier triumph.\nExiting to main menu...");
    						invalidBattleOption = false;
   							isPlayerOne = false;
   							isPlayerTwo = false;
   							isBattling = false;
    					}
    				// Heal	
						} else if (battleOption.equals(mode2)) {
							int randomHealOption = random.nextInt(3);
							if (randomHealOption == 0) {
	        					playerOne.heal(this.numCharacters);
							} else if (randomHealOption == 1) {
								playerOne.impenetrableFog(this.numCharacters);
							} else {
								playerOne.solarFlareBurst(this.numCharacters);
							}						
	        				isPlayerOne = false;
	        				isPlayerTwo = true;
	        				if (this.playerTwo.currHp <= 0) {
	    						System.out.println("So it ends..." + this.playerTwo.name + " falls, and the Realms themselves bow to your strength, " + this.playerOne.name + ".\nCarry this victory with honor. Few ever force the storm to witness thier triumph.\nExiting to main menu...");
	    						invalidBattleOption = false;
	   							isPlayerOne = false;
	   							isPlayerTwo = false;
	   							isBattling = false;
	    					}
    				// Forfeit
						} else {
							invalidBattleOption = false;
							isPlayerOne = false;
							isPlayerTwo = false;
							isBattling = false;
						}
					} else {
						System.out.println(errorMessage);
					}
				}
				invalidBattleOption = true;
			}

			// The Computer logic for Player 1 Mode
			while (isPlayerTwo) {
				
			if (difficultyLevel == 1) {
				System.out.println("It is now " + this.playerTwo.name + "'s turn.");
				int randomInt = random.nextInt(2);
				// Attack - Randomly selected
				if (randomInt == 0) {
					playerTwo.attack(this.playerOne);
						isPlayerTwo = false;
						isPlayerOne = true;
						if (this.playerOne.currHp == 0) {
    					System.out.println("Was that all you had " + this.playerOne.name + "?\nEven with the storm bending to you, you couldn't bring down " + this.playerTwo.name + ".\nCome back when the elements stop pitying you.\nExiting to main menu...");
						isBattling = false;
					}
				// Heal - Randomly selected	
					} else if (randomInt == 1) {
    				playerTwo.heal(this.numCharacters);
    				isPlayerTwo = false;
    				isPlayerOne = true;
    				if (this.playerOne.currHp == 0) {
    					System.out.println("Was that all you had " + this.playerOne.name + "?\nEven with the storm bending to you, you couldn't bring down " + this.playerTwo.name + ".\nCome back when the elements stop pitying you.\nExiting to main menu...");
						invalidBattleOption = false;
							isPlayerOne = false;
							isPlayerTwo = false;
							isBattling = false;
					}
				}
			} else {
				int move = playerTwo.calculateBestMove(this.playerOne);
				System.out.println("It is now " + this.playerTwo.name + "'s turn.");
				if (move == 1) {
					playerTwo.attack(this.playerOne);
					isPlayerTwo = false;
					isPlayerOne = true;
					if (this.playerOne.currHp == 0) {
					System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
					isBattling = false;
				}
			// Heal - Randomly selected	
				} else if (move == 2) {
					playerTwo.heal(this.numCharacters);
					// p2CharacterStats[0] += healAmount;
					isPlayerTwo = false;
					isPlayerOne = true;
					if (this.playerOne.currHp == 0) {
						System.out.println("Yay! " + this.playerTwo.name + " has won! Exiting to main menu...");
						invalidBattleOption = false;
						isPlayerOne = false;
						isPlayerTwo = false;
						isBattling = false;
					}
				}
			}

			} // End of isPlayerTwo while loop
		roundCounter += 1;
		}
	}

	public void playOptionSix() {
		System.out.println("--- GAME CREDITS ---");
		System.out.println("Code developed by Michael S. Quezada");
		System.out.println("Sources:\nCS1301:\nUnit 1 Material: Instructor Montserrat Molina and\nAssisted by Asif Rahman\nw3Schools.com\ngeeksforgeeks.org\nYoutube.com");
		System.out.println("Supported by my wife and family\n");
	}

	// TODO: Implement playRecursively() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
	public int playRecursively(int maxRounds) {
		int playerOneWinner = playerChoice[0] - 1;
		// Base Case
		if (maxRounds == 0) {
			return -1;
		}

		if (this.playerOne.currHp <= 0) {
			return 1;
		}
		if (this.playerTwo.currHp <= 0) {
			return 2;
		}

		// Player 1: Medium
		int move = playerOne.calculateBestMove(this.playerTwo);

		if (move == 1) {
			// Attack
			playerOne.attack(this.playerTwo);
		} else {
			// Heal
			playerOne.heal(this.numCharacters);
		}

		if (this.playerTwo.currHp <= 0) {
			return 1;
		}

		// Player 2: Easy
		Random random = new Random();
		int randomInt = random.nextInt(2);
		// Attack - Randomly selected
		if (randomInt == 0) {
			playerTwo.attack(this.playerOne);
		// Heal - Randomly selected	
			} else if (randomInt == 1) {
				playerTwo.heal(this.numCharacters);
				if (this.playerOne.currHp == 0) {
					return 2;
				}
			}
		// Rercursive Call
		return playRecursively(maxRounds - 1);
	}
	// TODO: Implement selectCharacter() - DO NOT MODIFY METHOD NAME, MUST REMAIN PRIVATE, YOU MAY MODIFY RETURN & PARAMETERS AS NEEDED
	public void selectCharacter(int index) { 
		boolean invalidOption = true;
		while (invalidOption) {
			try {
				playerChoice[index] = inputScanner.nextInt();
				inputScanner.nextLine();
				if (playerChoice[index] >= 1 && playerChoice[index] <= this.numCharacters) {
					if (playerNumber[index] == 1) {
						this.playerOne = characters[playerChoice[index] - 1];
						invalidOption = false;
					} else {
						if (playerChoice[0] != playerChoice[1]) {
							this.playerTwo = characters[playerChoice[index] - 1];
							invalidOption = false;
						} else {
							System.out.println(playerOneName + " selected that character. Please select a different character.");
						}
					}
				} else {
					System.out.println("Please select a number between 1 and " + this.numCharacters);
				}

			} catch (Exception e) {
				System.out.println("Please enter a valid number.");
				inputScanner.next();
			}
		}	
	}// End of selectCharacters method

	// TODO: Implement any additional methods as needed for game logic.
	// Prints out the Extended Main Menu and validates the user input
	public void extendedMainMenu() {
		System.out.println("\nWelcome to the Ultimate Battle Simulator!");
		System.out.println("What would you like to do?");
		System.out.println("1. Play a one player game");
		System.out.println("2. Play a two player game");
		System.out.println("3. Watch a Recursive Battle");
		System.out.println("4. Stormfall: The Wild Realms");
		System.out.println("5. Change Universe");
		System.out.println("6. View game credits");
		System.out.println("7. Exit");

		while (invalidMode) {
	    	// User input for Game Mode
	    	String modeChoice = inputScanner.nextLine();
	    	if (modeChoice.equals(mode1) || modeChoice.equals(mode2) || modeChoice.equals(mode3) || modeChoice.equals(mode4) || modeChoice.equals(mode5) || modeChoice.equals(mode6) || modeChoice.equals(mode7)) {
	    		invalidMode = false;
	    		gameMode = modeChoice;
	    	} else {
	    		System.out.println(errorMessage);
	    	}
		}
	} // End of extendedMainMenu

	// Prints out the Character Menu
	public void characterMenu() {
		for (int i = 0; i < this.characters.length; i++) {
				System.out.println(i + 1 + ". " + this.characters[i]);
			}
	}

	// Generates a random int used for selecting random Characters
	// Checks that it is not equal to player 1.
	public void randomPlayerCharacter(int player) {
		while (invalidOpponentOption) {
			int randomInt = random.nextInt(this.numCharacters) + 1;
			if (player == 1) {
				randomCharacterOneIndex = randomInt - 1;
				invalidOpponentOption = false;
			} else if (randomInt != playerChoice[0]) {
				randomCharacterTwoIndex = randomInt - 1;
				invalidOpponentOption = false;	
			}	
		}
	}
			

} 