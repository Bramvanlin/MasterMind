package masterMind;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MasterMindFunctions masterMindFunctions = new MasterMindFunctions();
		Scanner sc = new Scanner(System.in);
		boolean isPlaying = true;

		int totalNum = masterMindFunctions.codeLengthGenerator();
	
		String[] secretCodeFields = masterMindFunctions.randomCodeGenerator();

		boolean hasWon = false;
		
		for (int row = 1;row <= 10; row++) {
			System.out.println("You are on row: "+ row);
			for (String secretCodeField : secretCodeFields) {
				System.out.println(secretCodeField);
			}

			String[] codeBreakerHole = masterMindFunctions.userInputCheck();

			for (String codehole : codeBreakerHole) {
				System.out.println(codehole);
			}

			String[] codeMakerHole = masterMindFunctions.holesCheck();
			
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