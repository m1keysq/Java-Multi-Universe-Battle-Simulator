import java.util.Random;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------
// NOTE: NO USER INPUT LOGIC SHOULD BE HANDLED IN THIS CLASS AT ALL - DO NOT IMPORT SCANNER.

public class Character {
	// TODO: Attributes
	// Attributes for Character Name and Stats
	String name;
	int maxHp;
	int currHp;
	int attack;
	int defense;

	Random random = new Random();

	// Default Constructor - DO NOT MODIFY
	public Character() {};

	// Constructor that should take in name, maxHp, attack, and defense, and set all attribute value
	// DO NOT MODIFY PARAMETERS
	public Character(String name, int maxHp, int attack, int defense) {
		this.name = name;
		this.currHp = maxHp;
		this.maxHp = maxHp;
		this.attack = attack;
		this.defense = defense;
	}

	// Implement all of the following getters for all attributes
	// DO NOT DELETE ANY GETTER - MODIFY RETURN AS NEEDED
	// Getters
	public String getName() {
		return this.name;
	}

	public int getMaxHp() {
		return this.maxHp;
	}

	public int getCurrHp() {
		return this.currHp;
	}

	public int getAttack() {
		return this.attack;
	}

	public int getDefense() {
		return this.defense;
	}

	// Implement all of the following setters for all attributes
	// DO NOT DELETE ANY SETTER - MODIFY RETURN & PARAMETERS AS NEEDED
	// Setters
	public String setName(String name) {
		return this.name;
	}

	public int setMaxHp(int maxHp) {
		return this.maxHp;
	}

	public int setCurrHp(int currHp) {
		return this.currHp;
	}

	public int setAttack(int attack) {
		return this.attack;
	}

	public int setDefense(int defense) {
		return this.defense;
	}

	// TODO: Implement heal() - DO NOT MODIFY METHOD HEADER.
	// Method used to formulate the heal amount 
	public void heal(int numCharacters) {
		
		int upperBound = numCharacters + 1;
		int randomInt = random.nextInt(upperBound);
		int amount = 4 + (randomInt % 3);
		// maxHeal is calculated to ensure a character does not heal past their max HP
		int maxHeal = this.maxHp - this.currHp;
		// If the calculated heal amount is greater than max HP: 
		//current HP = max HP, else current HP is increased by the calc heal amt
		if (amount >= maxHeal) {
    		this.currHp += maxHeal;
    	} else {
    		this.currHp += amount;
    	}
    	// Output character's heal amount and current HP 
		System.out.println(this.name + " has healed by " + amount + "!");
		System.out.println(this.name + " now has " + this.currHp + " hp.\n");
	}

	// TODO: Implement attack() - DO NOT MODIFY METHOD HEADER.
	// Method used to formulate the attack amount
	public void attack(Character opponent) {
		// Calculate Total Damage (char attack - opp def)
		int damage = this.attack - opponent.defense;
		// Deduct damage from current HP
		opponent.currHp -= damage;
		// Output character's attack move and opponents defense and new current HP
		System.out.println(this.name + " has attacked " + opponent.name + " with an attack strength of " + this.attack + ".");
		System.out.println(opponent.name + " has defended by " + opponent.defense + ".");
		System.out.println(opponent.name + " now has " + opponent.currHp + " HP.\n");
	}
	// Method that reduces player 1 hp without defense help
	public void eruptVolcano(int numCharacters) {
		int upperBound = numCharacters + 1;
		int randomInt = random.nextInt(upperBound);
		int damage = 2 + (randomInt % 4);
		// damage variable will take HP from the player 1
		this.currHp -= damage;
		// Output the type of environment effect and current stats
		System.out.println("A violent volcanic eruption engulfs the battlefield,\ncausing devastating extra damage!");
		System.out.println("The volcanic eruption has caused " + damage + " points in damage.");
		System.out.println(this.name + " now has " + this.currHp + " HP.\n");
	}

	// Method that will randomly reduce the amount of healing the player can apply
	public void impenetrableFog(int numCharacters) {
		int upperBound = numCharacters + 1;
		int randomInt = random.nextInt(upperBound);
		int amount = 1;
		// maxHeal is calculated to ensure a character does not heal past their max HP
		int maxHeal = this.maxHp - this.currHp;
		// If the calculated heal amount is greater than max HP: 
		//current HP = max HP, else current HP is increased by the calc heal amt
		if (amount >= maxHeal) {
    		this.currHp += maxHeal;
    	} else {
    		this.currHp += amount;
    	}
    	// Output the type of environmental effect and current stats
    	System.out.println("Thick, impenetrable fog settles in,\nweakening your ability to heal.");
    	System.out.println(this.name + " has healed by " + amount + "!");
		System.out.println(this.name + " now has " + this.currHp + " hp.\n");
	}

	// Method that reduces the Computer HP without defense help
	public void blastOfWind(Character opponent) {
		opponent.currHp -= this.attack;
		// Output the type of environmental effect and current stats
		System.out.println("A powerful blast of wind surges behind you,\nboosting your attack damage!");
		System.out.println(this.name + " has attacked " + opponent.name + " with an attack strength of " + this.attack + ".");
		System.out.println(opponent.name + " was unable to withstand the wind preventing them from defending.");
		System.out.println(opponent.name + " now has " + opponent.currHp + " HP.\n");
	}

	// Method that heals player 1 at a higher rate than the regular heal method
	public void solarFlareBurst(int numCharacters) {
		int upperBound = numCharacters + 1;
		int randomInt = random.nextInt(upperBound);
		int amount = 5 + (randomInt % 2);
		// maxHeal is calculated to ensure a character does not heal past their max HP
		int maxHeal = this.maxHp - this.currHp;
		// If the calculated heal amount is greater than max HP: 
		//current HP = max HP, else current HP is increased by the calc heal amt
		if (amount >= maxHeal) {
    		this.currHp += maxHeal;
    	} else {
    		this.currHp += amount;
    	}
    	// Output the type of environmental effect and current stats
    	System.out.println("A radiant solar flare washes over you, enhancing your healing...\nso long as you’re not already at your limit.");
    	System.out.println(this.name + " has healed by " + amount + "!");
		System.out.println(this.name + " now has " + this.currHp + " hp.\n");
	}

	// TODO: Implement calculateBestMove() - DO NOT MODIFY METHOD NAME. YOU MAY MODIFY THE METHOD RETURN & PARAMETERS AS NEEDED
	// Method used for Medium Computer gameplay
	public int calculateBestMove(Character opponent) {
		// 1 = attack
		// 2 = heal
		if((this.attack - opponent.defense) >= opponent.currHp) {
			// System.out.println("Opt 1");
			return 1;
		}		
		if (this.currHp <= (opponent.attack - this.defense)) {
			// System.out.println("Opt 2");
			return 2;
		}		
		if (this.currHp <= (this.maxHp - 5)) {
			// System.out.println("Opt 3");
			return 1;
		}		
		if (this.currHp >= opponent.currHp) {
			// System.out.println("Opt 4");
			return 1;
		}
		if ((Math.abs(this.currHp = opponent.currHp)) <= 5) {
			Random randomNum = new Random();
			double probability = randomNum.nextDouble();
			if (probability < 0.6) { //Lower threshold = def, Higher = off
				// System.out.println("Opt 5a");
				return 1;
			} else {
				// System.out.println("Opt 5b");
				return 2;
			}
		} else {
			// System.out.println("Opt 6");
			return 2;
		}
	}

	// Default toString() method already implemented. You may modify if you'd like, or leave it as is.
	// DO NOT DELETE
	@Override
    public String toString() {
        return this.name + ", HP=" + this.currHp + ", Attack=" + this.attack + ", Defense=" + this.defense;
    }

    // TODO: Implement any additional methods as needed for character logic.
}