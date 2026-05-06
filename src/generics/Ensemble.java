package generics;

import java.util.Arrays;

public class Ensemble<T extends Comparable<T>> implements Comparable<Ensemble<T>> {

    private Object[] tableau;
    private int taille;
    private int capacite;

    // ── Constructeur ──────────────────────────────────────────────────────────
    public Ensemble(int N) {
        this.capacite = N;
        this.tableau  = new Object[N];
        this.taille   = 0;
    }

    // ── 2) ajouter ────────────────────────────────────────────────────────────
    public boolean ajouter(T e) throws CapaciteDepasseeException {
        // Vérifier capacité
        if (taille >= capacite) {
            throw new CapaciteDepasseeException(
                    "Capacité maximale " + capacite + " dépassée !");
        }
        // Vérifier doublon
        for (int i = 0; i < taille; i++) {
            if (tableau[i].equals(e)) return false;
        }
        // Ajouter et trier
        tableau[taille++] = e;
        trierTableau();
        return true;
    }


    public boolean retirer(T e) {
        for (int i = 0; i < taille; i++) {
            if (tableau[i].equals(e)) {
                // Décaler les éléments vers la gauche
                for (int j = i; j < taille - 1; j++) {
                    tableau[j] = tableau[j + 1];
                }
                tableau[--taille] = null;
                return true;
            }
        }
        return false;
    }


    public void union(Ensemble<T> autre) throws CapaciteDepasseeException {
        for (int i = 0; i < autre.taille; i++) {
            @SuppressWarnings("unchecked")
            T elem = (T) autre.tableau[i];
            // ajouter() lève l'exception si capacité dépassée
            ajouter(elem);
        }
    }


    public void intersection(Ensemble<T> autre) {
        for (int i = taille - 1; i >= 0; i--) {
            if (!autre.contient((T) tableau[i])) {
                retirer((T) tableau[i]);
            }
        }
    }


    public Ensemble<T> scinder() throws CapaciteDepasseeException {
        int moitie1 = taille / 2;
        int moitie2 = taille - moitie1;

        Ensemble<T> second = new Ensemble<>(moitie2);

        // La seconde moitié va dans le nouvel ensemble
        for (int i = moitie1; i < taille; i++) {
            second.ajouter((T) tableau[i]);
            tableau[i] = null;
        }
        taille = moitie1;

        return second;
    }


    @Override
    public int compareTo(Ensemble<T> autre) {
        return Integer.compare(this.taille, autre.taille);
    }


    public boolean contient(T e) {
        for (int i = 0; i < taille; i++) {
            if (tableau[i].equals(e)) return true;
        }
        return false;
    }


    @SuppressWarnings("unchecked")
    private void trierTableau() {
        for (int i = 1; i < taille; i++) {
            T cle = (T) tableau[i];
            int j = i - 1;
            while (j >= 0 && ((T) tableau[j]).compareTo(cle) > 0) {
                tableau[j + 1] = tableau[j];
                j--;
            }
            tableau[j + 1] = cle;
        }
    }

    public int getTaille() { return taille; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < taille; i++) {
            sb.append(tableau[i]);
            if (i < taille - 1) sb.append(", ");
        }
        sb.append("}");
        return sb.toString();
    }
}