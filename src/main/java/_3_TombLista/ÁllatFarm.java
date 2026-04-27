package _3_TombLista;

import java.security.cert.TrustAnchor;
import java.util.Scanner;

public class ÁllatFarm {
    static void main(){
        Scanner bemenet=new Scanner(System.in);

        IO.print("Lábak száma: ");
        int lábak = bemenet.nextInt();
        IO.print("Szarvak száma: ");
        int szarvak = bemenet.nextInt();

        allatMeghatarozas(lábak, szarvak);
        bemenet.close();
    }
    public static void allatMeghatarozas(int lábakSzámam, int szarvakSzáma) {
        int állatokSzáma = lábakSzámam / 4;
        boolean voltMegoldás = false;

        for (int lovak = 1; lovak < állatokSzáma; lovak++) {
            for (int tehenek = 1; tehenek + lovak < állatokSzáma; tehenek++) {
                int unikornis = állatokSzáma - lovak - tehenek;

                if (lábakSzámam == 4 * (lovak + tehenek + unikornis) && szarvakSzáma == 2 * tehenek + unikornis) {
                    IO.println("Lovak: " + lovak);
                    IO.println("Tehenek: " + tehenek);
                    IO.println("Unikornisok: " + unikornis);
                    voltMegoldás= true;
                }
            }
        }
        if (!voltMegoldás) {
            IO.println("Nincs lehetséges megoldás");
        }
    }
}
