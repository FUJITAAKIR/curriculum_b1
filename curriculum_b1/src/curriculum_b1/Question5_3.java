package curriculum_b1;

public class Question5_3 {
	public static boolean isEven(int num) {
		return num % 2 == 0;
	}

	public static void main(String[] args) {
		int num1 = 7;
		int num2 = 10;
		if (isEven(num2)) {
			System.out.println(num2 + "は偶数です。");
		} else {
			System.out.println(num2 + "は奇数です。");
		}
		if (isEven(num1)) {
			System.out.println(num1 + "は偶数です。");
		} else {
			System.out.println(num1 + "は奇数です。");
		}
	}
}
