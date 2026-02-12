package jp.ac.kanazawait.ep.NakayamaS;

import jp.ac.kanazawait.ep.majorlabB.car.AbstCar;
import jp.ac.kanazawait.ep.majorlabB.car.TimeKeeper;
import jp.ac.kanazawait.ep.majorlabB.checker.ColorCheckerThread;
import lejos.hardware.Button;
import lejos.robotics.Color;

public class NakayamaSCar extends AbstCar {

	public static void main(String[] args) {
		TimeKeeper car = new NakayamaSCar();
		car.start();
	}

	public NakayamaSCar() {
		colorChecker = ColorCheckerThread.getInstance();
		driver = new NakayamaSNaiveDriver("B", "C");
		navigator = new NakayamaSNaiveLeftEdgeTracer();
	}

	@Override
	public void run() {

		NakayamaSNaiveLeftEdgeTracer leftTracer = new NakayamaSNaiveLeftEdgeTracer();
		NakayamaSNaiveRightEdgeTracer rightTracer = new NakayamaSNaiveRightEdgeTracer();

		boolean isLeft = true;       
		int lightBlueCount = 0;      
		int prevColor = -1;          
		
		driver.forward();

		while (!Button.ESCAPE.isDown() && colorChecker.getColorId() != Color.RED) {

			int currentColor = colorChecker.getColorId();

			// --- 青色を検知した瞬間だけ反応 ---
			if (currentColor == Color.CYAN && prevColor != Color.CYAN) {
				lightBlueCount++;

				// 奇数回：右エッジ、偶数回：左エッジ
				if (lightBlueCount % 2 == 1) {
					isLeft = false; // 右エッジ
				} else {
					isLeft = true;  // 左エッジ
				}
			}

			// navigator 切り替え
			navigator = isLeft ? leftTracer : rightTracer;
			navigator.decision(colorChecker, driver);

			prevColor = currentColor;
		}

		driver.stop();
	}
}

