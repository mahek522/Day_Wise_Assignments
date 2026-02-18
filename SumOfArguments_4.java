package Day_1;

public class SumOfArguments_4 {

	public static void main(String[] args) {
		
		int sum = 0;
		int countInvalid = 0;
		for(int i=0; i<args.length; i++) {
			try {
				int num = Integer.parseInt(args[i]);
				sum = sum + num;
			}
			catch(NumberFormatException e){
				countInvalid++;
			}
		}
		System.out.println("Sum of valid integers: "+sum);
        System.out.println("Number of Invalid integers: "+countInvalid);

	}

}
