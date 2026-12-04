package masterMind;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MasterMindFunctions masterMindFunctions = new MasterMindFunctions();
		Scanner sc = new Scanner(System.in);

		masterMindFunctions.codeLengthGenerator();
	
		String[] secretCodeFields = masterMindFunctions.randomCodeGenerator();

		boolean hasWon = false;
		boolean debug = true;
		
		if (debug == true) {
			for (String secretCodeField : secretCodeFields) {
				System.out.println(secretCodeField);
			}
		}
		
		for (int row = 1;row <= 10; row++) {
			System.out.println("You are on row: "+ row);

			String[] codeBreakerHoles = masterMindFunctions.userInput();
			
			masterMindFunctions.userInputCheck();

			for (String codehole : codeBreakerHoles) {
				System.out.println(codehole);
			}

			String[] codeMakerHoles = masterMindFunctions.compareUserInputWithSecretCode();
			
			System.out.println("\n=========================");
			System.out.print("|");
			for (String pin : codeMakerHoles) {
				System.out.print(pin + "|");
			}
			System.out.println("\n=========================");
			System.out.print("|");
			for (String guess : codeBreakerHoles) {
				System.out.print(guess + "|");
			}
			System.out.println("\n=========================\n");
			
			hasWon = masterMindFunctions.winCheck();
			
			if(hasWon == true){
				System.out.println("You won!! in: " +row +" Row(s)!!");
				break;
			}
		}
		
		if(hasWon == false) {
			System.out.println("you lost in 10 rows");
			System.out.println("BROOO YOU FUCKING LOSER!!!! BROOOOOO-");
		}
		sc.close();

	}

}