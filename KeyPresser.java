import java.awt.Robot;
import java.awt.event.KeyEvent;

public class KeyPresser {

    private Robot robot;
    private double holdPercent;

    public KeyPresser(Robot robot, int initialDelay, double holdPercent){
        this.robot = robot;
        // Delay for swithcing to H&H
        robot.delay(initialDelay);
        this.holdPercent = holdPercent;
    }

    public void play(int key, int duration, int octaveShift, double tempHoldPercent) {
        double prevHoldPercent = this.holdPercent;
        holdPercent = tempHoldPercent;
        play(key, duration, octaveShift);
        this.holdPercent = prevHoldPercent;
    }

    public void play(int key, int duration) {
        play(key, duration, 0);
    }

    public void play(int key, int duration, int octaveShift) {
        int hold = (int)(duration * holdPercent);
        int gap  = duration - hold;

        // Press modifier keys if needed
        if (octaveShift == 1) {
            robot.keyPress(KeyEvent.VK_SHIFT); // Hold Shift for +1 octave
        } else if (octaveShift == -1) {
            robot.keyPress(KeyEvent.VK_CONTROL);   // Hold Ctrl for -1 octave
        }

        robot.keyPress(key);
        robot.delay(hold);
        robot.keyRelease(key);
        if (octaveShift == 1) {
            robot.keyRelease(KeyEvent.VK_SHIFT);
        } else if (octaveShift == -1) {
            robot.keyRelease(KeyEvent.VK_CONTROL);
        }

        robot.delay(gap);
    }
    public void pause(int hold) {
        robot.delay(hold);
    }
}
