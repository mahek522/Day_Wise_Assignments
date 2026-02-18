package Day_1;

import java.util.Scanner;

public class StringEqualityCheck_3 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the 1st String: ");
		String s1 = scan.nextLine();
		System.out.println("Enter the 2nd String: ");
		String s2 = scan.nextLine();
		equalityCheck(s1,s2);
		scan.close();
	}
	public static void equalityCheck(String s1, String s2) {
		if(s1==s2) {
			System.out.println("References are equal");
		}
		else {
			System.out.println("References are unequal");
		}
		if(s1.equals(s2)) {
			System.out.println("Values are equal");
		}
		else {
			System.out.println("Values are unequal");
		}
	}

}
