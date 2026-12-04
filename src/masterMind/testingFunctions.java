package masterMind;

import java.util.Arrays;

public class testingFunctions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String[] values = {"AB","BC","CD","AE", "s"};
		boolean contains = Arrays.stream(values).anyMatch("s"::equals);
		
		System.out.println(contains);
		
	}

}
