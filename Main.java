import java.awt.event.KeyEvent;
import java.awt.Robot;

public class Main {
    static int BPM = 128;
    static int QUARTER = 60000 / BPM;
    static int WHOLE = QUARTER * 4;
    static int HALF = QUARTER * 2;
    static int EIGHTH = QUARTER / 2;
    static int SIXTEENTH = QUARTER / 4;

    static final int C = KeyEvent.VK_Z;
    static final int Cs = KeyEvent.VK_S;  // C#
    static final int D = KeyEvent.VK_X;
    static final int Ds = KeyEvent.VK_D;  // D#
    static final int E = KeyEvent.VK_C;
    static final int F = KeyEvent.VK_V;
    static final int Fs = KeyEvent.VK_G;  // F#
    static final int G = KeyEvent.VK_B;
    static final int Gs = KeyEvent.VK_H;  // G#
    static final int A = KeyEvent.VK_N;
    static final int As = KeyEvent.VK_J;  // A#
    static final int B = KeyEvent.VK_M;
    static final int REST = -1;

    public static int dotted(int duration){
        return duration + duration / 2;
    }


    public static void main(String... args) throws Exception {
        playLongJingleBells();
        
    }

    public static void playLongJingleBells() throws Exception {
        setBPM(105);
        KeyPresser player = new KeyPresser(new Robot(), 2000, 0.8);

        player.play(C, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(C, dotted(QUARTER));

        player.play(C, SIXTEENTH);
        player.play(C, SIXTEENTH);
        player.play(C, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(D, HALF);

        player.play(D, EIGHTH);
        player.play(As, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(E, HALF);
        
        player.play(C, EIGHTH, 1);
        player.play(C, EIGHTH, 1);
        player.play(As, EIGHTH);
        player.play(G, EIGHTH);
        player.play(A, HALF);

        player.play(C, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(C, dotted(QUARTER));

        player.play(C, SIXTEENTH);
        player.play(C, SIXTEENTH);
        player.play(C, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(D, HALF);

        player.play(D, EIGHTH);
        player.play(As, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(C, EIGHTH, 1);
        player.play(C, EIGHTH, 1);
        player.play(C, EIGHTH, 1);

        player.play(D, EIGHTH, 1);
        player.play(C, EIGHTH, 1);
        player.play(As, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, QUARTER);
        player.play(C, QUARTER, 1);

        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, QUARTER);
        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, QUARTER);

        player.play(A, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(F, dotted(EIGHTH));
        player.play(G, SIXTEENTH);
        player.play(A, HALF);
        

        player.play(As, EIGHTH);
        player.play(As, EIGHTH);
        player.play(As, EIGHTH);
        player.play(As, EIGHTH);

        player.play(As, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, SIXTEENTH);
        player.play(A, SIXTEENTH);
        player.play(A, EIGHTH);
        player.play(G, EIGHTH);
        player.play(G, EIGHTH);
        player.play(A, EIGHTH);
        player.play(G, QUARTER);
        player.play(C, QUARTER, 1);

        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, QUARTER);
        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, QUARTER);

        player.play(A, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(F, dotted(EIGHTH));
        player.play(G, SIXTEENTH);
        player.play(A, HALF);

        player.play(As, EIGHTH);
        player.play(As, EIGHTH);
        player.play(As, EIGHTH);
        player.play(As, EIGHTH);

        player.play(As, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, EIGHTH);
        player.play(A, SIXTEENTH);
        player.play(A, SIXTEENTH);
        player.play(C, EIGHTH, 1);
        player.play(C, EIGHTH, 1);
        player.play(As, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, HALF);

    }

    public static void setBPM(int bpm){
        BPM = bpm;
        QUARTER = 60000 / BPM;
        WHOLE = QUARTER * 4;
        HALF = QUARTER * 2;
        EIGHTH = QUARTER / 2;
        SIXTEENTH = QUARTER / 4;
    }

    public static void playOdeToJoy() throws Exception {
        setBPM(128);
        int octave = -1;
        KeyPresser player = new KeyPresser(new Robot(), 2000, 0.9);

        player.play(E, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(G, QUARTER, octave);

        player.play(G, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(D, QUARTER, octave);

        player.play(C, QUARTER, octave);
        player.play(C, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(E, QUARTER, octave);

        player.play(E, dotted(QUARTER), octave);  // dotted quarter (1.5× quarter)
        player.play(D, EIGHTH, octave);
        player.play(D, HALF, octave);

        player.play(E, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(G, QUARTER, octave);

        player.play(G, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(D, QUARTER, octave);

        player.play(C, QUARTER, octave);
        player.play(C, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(E, QUARTER, octave);

        player.play(D, dotted(QUARTER), octave);  // dotted quarter
        player.play(C, EIGHTH, octave);
        player.play(C, HALF, octave);

    }

    public static void playGoldenHour() throws Exception {
        playGoldenHour(2000);
    }

    public static void playGoldenHour(int initialDelay) throws Exception {
        setBPM(200);
        int octave = 0;
        KeyPresser player = new KeyPresser(new Robot(), initialDelay, 0.7);

        player.play(F, EIGHTH, octave, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH, octave, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH, octave, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH, octave, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);

        player.play(E, EIGHTH, 0, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(G, EIGHTH);
        player.play(B, EIGHTH);
        player.play(C, EIGHTH, 1);
        player.play(B, EIGHTH);
        player.play(G, EIGHTH);

        player.play(E, EIGHTH, 0, 1);
        player.play(F, EIGHTH);
        player.play(A, EIGHTH);
        player.play(B, EIGHTH);
        player.play(A, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(F, EIGHTH);
        player.play(A, EIGHTH);
        player.play(B, EIGHTH);
        player.play(A, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(F, EIGHTH);
        player.play(A, EIGHTH);
        player.play(B, EIGHTH);
        player.play(A, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH, 0, 1);
        player.play(F, EIGHTH);
        player.play(A, EIGHTH);
        player.play(B, EIGHTH);
        player.play(A, EIGHTH);
        player.play(F, EIGHTH);

        player.play(D, EIGHTH, 0, 1);
        player.play(E, EIGHTH);
        player.play(F, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH);
        player.play(D, EIGHTH, 0, 1);
        player.play(E, EIGHTH);
        player.play(F, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH);
        player.play(D, EIGHTH, 0, 1);
        player.play(E, EIGHTH);
        player.play(F, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH);
        player.play(D, EIGHTH, 0, 1);
        player.play(E, EIGHTH);
        player.play(F, EIGHTH);
        player.play(G, EIGHTH);
        player.play(F, EIGHTH);
        player.play(E, EIGHTH);
    }

    public static void playJingleBells() throws Exception {
        int octave = 0;
        setBPM(240);
        KeyPresser player = new KeyPresser(new Robot(), 2000, 0.8);

        player.play(E, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(E, HALF, octave);

        player.play(E, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(E, HALF, octave);
        
        player.play(E, QUARTER, octave);
        player.play(G, QUARTER, octave);
        player.play(C, dotted(QUARTER), octave);
        player.play(D, EIGHTH, octave);
        player.play(E, WHOLE, octave);

        player.play(F, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(F, dotted(QUARTER), octave);
        player.play(F, EIGHTH, octave);
        player.play(F, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(E, EIGHTH, octave);
        player.play(E, EIGHTH, octave);
        player.play(E, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(D, HALF, octave);
        player.play(G, HALF, octave);
    }
    

    public static void playBroderJacob() throws Exception {
        setBPM(240);
        int octave = 0;
        KeyPresser player = new KeyPresser(new Robot(), 2000, 0.8);
        player.play(C, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(C, QUARTER, octave);

        player.play(C, QUARTER, octave);
        player.play(D, QUARTER, octave);
        player.play(E, QUARTER, octave);
        player.play(C, QUARTER, octave);

        player.play(E, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(G, HALF, octave);

        player.play(E, QUARTER, octave);
        player.play(F, QUARTER, octave);
        player.play(G, HALF, octave);

        player.play(G, EIGHTH, octave);
        player.play(A, EIGHTH, octave);
        player.play(G, EIGHTH, octave);
        player.play(F, EIGHTH, octave);
        player.play(E, QUARTER, octave);
        player.play(C, QUARTER, octave);
        
        player.play(G, EIGHTH, octave);
        player.play(A, EIGHTH, octave);
        player.play(G, EIGHTH, octave);
        player.play(F, EIGHTH, octave);
        player.play(E, QUARTER, octave);
        player.play(C, QUARTER, octave);
    }
}