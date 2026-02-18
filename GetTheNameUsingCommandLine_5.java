package Day_1;

public class GetTheNameUsingCommandLine_5 {

	public static void main(String[] args) {
		
		if (args.length == 0) {
		     System.out.println("Please enter your name using the command line.");
		} 
		else {
		     System.out.println("Your name is: " + args[0]);
		}


	}

}
