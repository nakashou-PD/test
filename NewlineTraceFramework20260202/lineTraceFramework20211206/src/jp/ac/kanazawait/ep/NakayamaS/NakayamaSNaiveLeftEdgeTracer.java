package jp.ac.kanazawait.ep.NakayamaS;

import jp.ac.kanazawait.ep.majorlabB.checker.ColorChecker;
import jp.ac.kanazawait.ep.majorlabB.driver.MotorDriver;
import jp.ac.kanazawait.ep.majorlabB.navigator.Navigator;
import lejos.robotics.Color;

public class NakayamaSNaiveLeftEdgeTracer implements Navigator {

	/**
	 * {@inheritDoc}
	 */
	private boolean prevBlack = false;

	@Override
	public void decision(ColorChecker colorChecker, MotorDriver driver) {

	    int color = colorChecker.getColorId();

	    if (color == Color.BLACK || color == Color.YELLOW) {
	        if (prevBlack) {
	            driver.turnLeftSharply(); // 連続 → 強
	        } else {
	            driver.turnLeft();        // 初回 → 弱
	        }
	        prevBlack = true;

	    } else if (color == Color.WHITE) {
	        driver.turnRight();
	        prevBlack = false;

	    } else {
	        driver.goStraight();
	        prevBlack = false;
	    }
	}

}