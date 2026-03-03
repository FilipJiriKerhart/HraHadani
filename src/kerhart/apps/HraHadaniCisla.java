package kerhart.apps;

import java.util.Scanner;
import kerhart.hry.hadani.MyslimSiCislo;
import kerhart.hry.hadani.HadamCislo;

public class HraHadaniCisla {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean bezi = true;

        while (bezi) {
            System.out.println("--- MENU ---");
            System.out.println("1. Hra (Hada uzivatel)");
            System.out.println("2. Hra (Hada pocitac)");
            System.out.println("3. Konec");
            System.out.print("Zadej volbu: ");

            int volba = sc.nextInt();

            if (volba == 1) {
                MyslimSiCislo m = new MyslimSiCislo();
                System.out.print("Zadej minimum: ");
                int min = sc.nextInt();
                System.out.print("Zadej maximum: ");
                int max = sc.nextInt();
                m.myslimSi(min, max);

                boolean uhadnuto = false;
                int pokusy = 0;

                while (!uhadnuto) {
                    System.out.print("Tvuj tip: ");
                    int tip = sc.nextInt();
                    pokusy++;
                    int vysledek = m.hadani(tip);

                    if (vysledek == -1) {
                        System.out.println("Moje cislo je vetsi.");
                    } else if (vysledek == 1) {
                        System.out.println("Moje cislo je mensi.");
                    } else {
                        System.out.println("Uhadl jsi! Pocet pokusu: " + pokusy);
                        uhadnuto = true;
                    }
                }

            } else if (volba == 2) {
                MyslimSiCislo m = new MyslimSiCislo();
                HadamCislo h = new HadamCislo();

                System.out.print("Zadej minimum: ");
                int min = sc.nextInt();
                System.out.print("Zadej maximum: ");
                int max = sc.nextInt();
                m.myslimSi(min, max);

                boolean uhadnuto = false;
                int pokusy = 0;

                while (!uhadnuto) {
                    int tip = h.tipni(min, max);
                    System.out.println("Pocitac hada: " + tip);
                    pokusy++;
                    int vysledek = m.hadani(tip);

                    if (vysledek == 0) {
                        System.out.println("Pocitac to uhadl na " + pokusy + " pokus.");
                        uhadnuto = true;
                    }
                }

            } else if (volba == 3) {
                bezi = false;
            } else {
                System.out.println("Spatna volba, zkus to znovu.");
            }
            System.out.println();
        }
    }
}