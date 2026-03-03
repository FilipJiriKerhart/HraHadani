package kerhart.hry.hadani;

import java.util.Random;

public class HadamCislo {
    public int tipni(int min, int max) {
        Random r = new Random();
        return r.nextInt(max - min + 1) + min;
    }
}