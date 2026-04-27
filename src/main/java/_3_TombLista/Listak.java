package _3_TombLista;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Listak {
    static void main(){
        int[] tömb = {10, 4, 6, 8, 3};
        List<Integer> lista = new ArrayList<Integer>();// <> diamond operator

        for (int elem : tömb){
            lista.add(elem);
        }

        IO.println("Lista elemei: "+ lista);

        IO.println(lista);

        List<Integer> újLista=new ArrayList<>();
        újLista.add(5);
        újLista.add(10);
        újLista.add(15);
        újLista.add(20);
        IO.print(újLista);
        for (int i = 0; i < újLista.size(); i++) {
            IO.print(újLista.get(i)+" ");
        }

        újLista = new ArrayList<>(){{
            for (int i = 1; i <5; i++) add(i);
        }};
        IO.print(újLista);

        Collections.sort(lista);
        IO.print("\nSorrendbe a lista: "+lista);

        Integer max = Collections.max(lista);
        újLista.removeFirst();
        IO.print("\n"+újLista);

        List<Integer> unmodifiableList = Collections.unmodifiableList(lista);
        List<Integer> immutableList = Arrays.asList(new Integer[]{1, 2, 3, 4, 5});
        //immutableList.remove(2);
        //immutableList.add(20);
        List<Integer> collect = Stream.of(1, 2, 3, 4, 5).collect(Collectors.toList());

        immutableList=Stream.of(1, 2, 3, 4, 5).toList();
        immutableList=List.of(1, 2, 3, 4, 5);
        immutableList=List.copyOf(lista);

        immutableList=new ArrayList<>(immutableList);
        immutableList.add(100);


    }
}
