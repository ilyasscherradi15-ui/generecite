package generics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class MainTest {
    public static void main(String[]args) throws CapaciteDepasseeException {
        System.out.println("         TEST EXERCICE 2 - Pair        ");
        System.out.println("\ngetMax");
        Pair<Integer,Integer>p1=new Pair<>(10,25);
        System.out.println("Paire:"+p1);
        System.out.println("Max:"+OperationPair.getMax(p1));

        Pair<String,String>p2=new Pair<>("Banane","Apple");
        System.out.println("Paire:"+p2);
        System.out.println("Max:"+OperationPair.getMax(p2));

        System.out.println("\n TriListePair");
        List<Pair<String, Integer>> liste = new ArrayList<>();
        liste.add(new Pair<>("Banane", 3));
        liste.add(new Pair<>("Abricot", 5));
        liste.add(new Pair<>("Abricot", 2));
        liste.add(new Pair<>("Cerise", 1));
        System.out.println("Avant tri : " + liste);
        OperationPair.TriListePair(liste);
        System.out.println("Après tri : " + liste);

        System.out.println("\nsomme ");
        Pair<Integer, Double> p3 = new Pair<>(5, 3.14);
        System.out.println("Paire : " + p3);
        System.out.println("Somme : " + OperationPair.somme(p3));

        System.out.println("\n collectionToTableauV1 ");
        List<Pair<Integer, Integer>> col1 = new ArrayList<>();
        col1.add(new Pair<>(1, 2));
        col1.add(new Pair<>(3, 4));
        col1.add(new Pair<>(5, 6));
        double[] tab1 = OperationPair.collectionToTableauV1(col1);
        System.out.println("Sommes : " + Arrays.toString(tab1));

        System.out.println("\n collectionToTableauV2");
        List<Pair<Integer,Double>> col2=new ArrayList<>();
        col2.add(new Pair<>(1,1.5));
        col2.add(new Pair<>(2,2.5));
        col2.add(new Pair<>(3,0.5));
        double[]tab2=OperationPair.collectionToTableauV2(col2);
        System.out.println("Sommes:"+Arrays.toString(tab2));

        System.out.println("    \n   TEST EXERCICE 3 - Ensemble      ");
        System.out.println("\n ajouter ");
        Ensemble<Integer> e1 = new Ensemble<>(6);
        e1.ajouter(5);
        e1.ajouter(2);
        e1.ajouter(8);
        e1.ajouter(2);
        e1.ajouter(1);
        System.out.println("Ensemble e1 : " + e1);

        System.out.println("\n retirer ");
        e1.retirer(2);
        System.out.println("Après retirer(2) : " + e1);

        System.out.println("\nunion ");
        Ensemble<Integer> e2 = new Ensemble<>(6);
        e2.ajouter(3);
        e2.ajouter(8);
        e2.ajouter(9);
        System.out.println("Ensemble e2 : " + e2);
        e1.union(e2);
        System.out.println("e1 après union avec e2 : " + e1);

        System.out.println("\n intersection ");
        Ensemble<Integer> e3 = new Ensemble<>(6);
        e3.ajouter(1);
        e3.ajouter(3);
        e3.ajouter(5);
        e3.ajouter(7);
        System.out.println("e1 avant intersection : " + e1);
        System.out.println("e3                    : " + e3);
        e1.intersection(e3);
        System.out.println("e1 après intersection : " + e1);

        System.out.println("\n scinder ");
        Ensemble<Integer> e4 = new Ensemble<>(10);
        e4.ajouter(10); e4.ajouter(20); e4.ajouter(30);
        e4.ajouter(40); e4.ajouter(50); e4.ajouter(60);
        System.out.println("Avant scinder : " + e4);
        Ensemble<Integer> e5 = e4.scinder();
        System.out.println("Moitié 1 : " + e4);
        System.out.println("Moitié 2 : " + e5);

        System.out.println("\n compareTo ");
        System.out.println("e4.taille=" + e4.getTaille() + " vs e5.taille=" + e5.getTaille());
        int cmp = e4.compareTo(e5);
        if (cmp < 0)       System.out.println("e4 < e5");
        else if (cmp == 0) System.out.println("e4 == e5");
        else               System.out.println("e4 > e5");

        System.out.println("\n Test avec String ");
        Ensemble<String> es = new Ensemble<>(5);
        es.ajouter("Zara");
        es.ajouter("Alice");
        es.ajouter("Bob");
        es.ajouter("Alice"); // doublon
        System.out.println("Ensemble de Strings : " + es);

        System.out.println("\n Test CapaciteDepasseeException ");
        Ensemble<Integer> petit = new Ensemble<>(2);
        petit.ajouter(1);
        petit.ajouter(2);
        petit.ajouter(3);

    }

}
