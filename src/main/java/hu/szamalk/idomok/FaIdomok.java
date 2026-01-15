package hu.szamalk.idomok;

import java.util.ArrayList;
import java.util.List;

public class FaIdomok {

    private List<FaIdom> lista = new ArrayList<>();

    public void add(FaIdom f) {
        lista.add(f);
    }

    public double osszSuly() {
        double sum = 0;
        for (FaIdom f : lista) {
            sum += f.suly();
        }
        return sum;
    }

    public double osszGombSuly() {
        double sum = 0;
        for (FaIdom f : lista) {
            if (f instanceof Gomb) {
                sum += f.suly();
            }
        }
        return sum;
    }

    public FaIdom minV() {
        FaIdom min = lista.get(0);
        for (FaIdom f : lista) {
            if (f.terfogat() < min.terfogat()) {
                min = f;
            }
        }
        return min;
    }

    public FaIdom maxV() {
        FaIdom max = lista.get(0);
        for (FaIdom f : lista) {
            if (f.terfogat() > max.terfogat()) {
                max = f;
            }
        }
        return max;
    }
}
