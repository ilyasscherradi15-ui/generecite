package generics;

import java.util.Collection;
import java.util.List;

public class OperationPair {


    public static <U extends Comparable<U>> U getMax(Pair<U, U> p) {
        return p.getFst().compareTo(p.getSnd()) >= 0 ? p.getFst() : p.getSnd();
    }


    public static <U extends Comparable<U>, V extends Comparable<V>>
    void TriListePair(List<Pair<U, V>> liste) {
        liste.sort((p1, p2) -> {
            int cmp = p1.getFst().compareTo(p2.getFst());
            if (cmp != 0) return cmp;
            return p1.getSnd().compareTo(p2.getSnd());
        });
    }
    public static <U extends Number, V extends Number>double somme(Pair<U,V> p){
        return p.getFst().doubleValue() +p.getSnd().doubleValue();
    }

    public static <U extends Number> double[] collectionToTableauV1(Collection<Pair<U,U>> liste){
        double[] result = new double[liste.size()];
        int i =0;
        for(Pair<U,U> p : liste){
            result[i++]=p.getFst().doubleValue()+p.getSnd().doubleValue();
        }
        return result;
    }
    public static double[] collectionToTableauV2(Collection<? extends Pair<? extends Number,?extends Number>>liste){
        double[] result=new double[liste.size()];
        int i=0;
        for(Pair<? extends Number,?extends Number>p:liste){
            result[i++]=p.getFst().doubleValue()+p.getSnd().doubleValue();
        }
        return result;
    }
}
