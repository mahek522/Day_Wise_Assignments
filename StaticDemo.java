package Day_1;

public class StaticDemo {

	static int count;
	static {
		count = 10;
		System.out.println("Static block executed.");
	}
	static void showCount() {
		System.out.println("Count= "+count);
		System.out.println("Static method executed");
	}
	public static void main(String[] args) {
		System.out.println("Inside main method.");
		StaticDemo.showCount();
		StaticDemo.count=25;
		StaticDemo.showCount();
	}

}
