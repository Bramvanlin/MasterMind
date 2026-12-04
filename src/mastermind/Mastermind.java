package mastermind;
 
import java.util.Scanner;
 
public class Mastermind {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MasterMindFunctions masterMindFunctions = new MasterMindFunctions();
		Scanner sc = new Scanner(System.in);
		boolean isPlaying = true;
		
		int totalNum = masterMindFunctions.codeLengthGenerator();
 
		String[] secretCodeFields = masterMindFunctions.randomCodeGenerator();
 
		while (isPlaying == true) {
		for (String secretCodeField : secretCodeFields) {
			System.out.println(secretCodeField);
		}
		String[] codeBreakerHoleInput = masterMindFunctions.userInput();
		String[] codeBreakerHoleCheck = masterMindFunctions.userInputCheck();
 
		for (String codehole : codeBreakerHole) {
			System.out.println(codehole);
		}
 
		String[] codeMakerHole = masterMindFunctions.compareUserInputWithSecretCode();
		
		}
		sc.close();
	}
 
}
