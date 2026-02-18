package Day_1;

import java.util.Scanner;

public class LeapYear_7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Year: ");
		int year = sc.nextInt();
		if (year < 1582) {
            System.out.println("LeapYear program works only for year >= 1582.");
        } 
        else if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("Year "+year+" is a Leap Year");
        } 
        else {
            System.out.println("Year "+year+" is not a Leap Year");
        }
	}

}
