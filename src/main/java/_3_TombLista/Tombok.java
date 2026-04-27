package _3_TombLista;

public class Tombok {
    static void main() {
        final int tömbMérete = 5;
        int[] tömb = new int[tömbMérete];
        IO.println("Az int[] az objektumot képvisel?: " + (tömb instanceof Object));
        IO.println("A tömb mérete: " + tömb.length);
        IO.println((tömb));

        double[] lTömb = new double[10];
        IO.println(lTömb);
        IO.println(lTömb.length);

        tömb = new int[]{1, 2, 3, 4, 5};
        IO.println("Tömb elemeinek száma: "+tömb.length);
        for (int i = 0; i < tömb.length; i++) {
            IO.println(tömb[i]);
        }
        IO.println("Ugyan ez visszafele: ");
        for (int i = tömbMérete-1; i >= 0; i--) {
            IO.println(tömb[i]);
        }
        for (int i = 0; i < tömb.length; i++) {
            if (i==tömb.length-1){
                IO.println(tömb[i]);}
            else {
                IO.println(tömb[i]);
            }
        }
        int tömbIndex = 0;
        while(tömbIndex < tömbMérete){
            IO.println(tömb[tömbIndex]+ " ");
            tömbIndex++;
        }
        tömbIndex=0;
        do{
            IO.println(tömb[tömbIndex++]);
        } while (tömbIndex<tömbMérete);

        for (int szamok :tömb){
            IO.print(szamok+ "\n");
        }
    }
}
