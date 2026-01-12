package curriculum_b1;

public class Question5_5 {// メイン
	public static void main(String[] args) {
		Animal animal = new Animal();
		// setterで値を設定
		animal.setName("ライオン");
		animal.setLength(2.1);
		animal.setSpeed(80);

		// getterで値を取得して表示
		System.out.println("動物名:" + animal.getName());
		System.out.println("体長:" + animal.getLength() + "m");
		System.out.println("速度:" + animal.getSpeed() + "km/h");
	}
}
