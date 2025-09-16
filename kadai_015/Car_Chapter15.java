<<<<<<< HEAD
package java_basic_kadai.kadai_015;
=======
package kadai_015;
>>>>>>> ca816bc4efc45386ff2eedded5fd2ba4f0c4b9b9

public class Car_Chapter15 {
	private int gear = 1;
	private int speed = 10;
//	フィールドの宣言
	
	public void changeGear(int afterGear) {
		if (afterGear >= 1 && afterGear <= 5) {
			System.out.println("ギア" + gear + "から" + afterGear + "に切り替えました");
			gear = afterGear;
			speed = gear * 10;
		}else {
			gear = 1;
			speed = 10;
		}
	}
	
	public void run() {
		System.out.println("速度は時速" + speed + "kmです。");
	}
}
