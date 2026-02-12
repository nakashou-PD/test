package jp.ac.kanazawait.ep.NakayamaS;

import jp.ac.kanazawait.ep.majorlabB.checker.ColorChecker;
import jp.ac.kanazawait.ep.majorlabB.driver.MotorDriver;
import jp.ac.kanazawait.ep.majorlabB.navigator.Navigator;
import lejos.robotics.Color;

public class NakayamaSNaiveRightEdgeTracer implements Navigator {

    // 直前が黒（または黄）だったか
    private boolean prevBlack = false;

    @Override
    public void decision(ColorChecker colorChecker, MotorDriver driver) {

        int color = colorChecker.getColorId();

        if (color == Color.BLACK || color == Color.YELLOW) {

            if (prevBlack) {
                driver.turnRightSharply(); // 連続 → 強旋回
            } else {
                driver.turnRight();        // 初回 → 弱旋回
            }
            prevBlack = true;

        } else if (color == Color.WHITE) {

            driver.turnLeft();             // 外側 → 軽く戻す
            prevBlack = false;

        } else {

            driver.goStraight();
            prevBlack = false;
        }
    }
}
