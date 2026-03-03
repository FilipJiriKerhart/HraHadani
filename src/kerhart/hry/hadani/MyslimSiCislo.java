package kerhart.hry.hadani;

import java.util.Random;

public class MyslimSiCislo {
    public int cislo;
    public int min;
    public int max;

    public void myslimSi(int min, int max) {
        this.min = min;
        this.max = max;
        Random r = new Random();
        cislo = r.nextInt(max - min + 1) + min;
    }

    public int hadani(int tip) {
        if (tip < cislo) {
            return -1;
        } else if (tip > cislo) {
            return 1;
        } else {
            return 0;
        }
    }
}