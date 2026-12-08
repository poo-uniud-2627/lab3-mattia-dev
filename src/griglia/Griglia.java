// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 6: la Griglia<T>. Scadenza: domenica 29 novembre 2026. Il pezzo mancante: i campi e i corpi dei metodi.
package griglia;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * Una griglia di righe × colonne caselle, per qualunque tipo di valore T. Ogni casella è vuota o
 * contiene un valore (mai null). Le righe e le colonne si contano da 0, dall'alto e da sinistra.
 *
 * IL PEZZO MANCANTE: i campi e i corpi dei metodi segnati «scrivete qui». I contratti sono nei commenti.
 * Non cambiate le intestazioni dei metodi (nome, parametri, tipo restituito) né quella della classe.
 */
public class Griglia<T> implements Iterable<T> {
    // scrivete qui i campi che vi servono
    private int righe;
    private int colonne;
    private List<T> casella;
    
    /**
     * Una griglia con tutte le caselle vuote. Se righe < 1 o colonne < 1 lancia IllegalArgumentException.
     */
    public Griglia(int righe, int colonne) {
        if (righe < 1 || colonne < 1) {
            throw new IllegalArgumentException();
        }

        this.righe = righe;
        this.colonne = colonne;
        this.casella = new ArrayList<>();

        for (int i = 0; i < righe * colonne; i++) {
            casella.add(null);
        }
    }

    @Override 
    public Iterator<T> iterator() {
        // List<T> piene = new ArrayList<>();
        // for (T c : casella) {
        //     if (c != null) {
        //         piene.add(c);
        //     }
        // }
        // return piene.iterator();
        return new IteratoreGriglia<>(this);
    }

    /** Quante righe ha la griglia. */
    public int getRighe() {
        return this.righe; // scrivete qui
    }

    /** Quante colonne ha la griglia. */
    public int getColonne() {
        return this.colonne; // scrivete qui
    }

    /** Vero se la casella (riga, colonna) è dentro la griglia. */
    public boolean isDentro(int riga, int colonna) {
        return riga >= 0 && riga < this.righe && colonna >= 0 && colonna < this.colonne;
}

    /** Il valore nella casella, null se è vuota. Se la casella è fuori lancia IllegalArgumentException. */
    public T get(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException();
        }
        
        int indice = riga * this.colonne + colonna;
        return casella.get(indice);
    }

    /**
     * Mette valore nella casella, al posto di quello che c'era. Se la casella è fuori, o valore è null,
     * lancia IllegalArgumentException e non cambia niente.
     */
    public void metti(int riga, int colonna, T valore) {
        if(!isDentro(riga, colonna) || valore == null){
            throw new IllegalArgumentException();
        }

        int indice = riga * this.colonne + colonna;
        casella.set(indice, valore);

    }

    /** Svuota la casella (se era già vuota non cambia niente). Se è fuori lancia IllegalArgumentException. */
    public void svuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException();
        }

        int indice = riga * this.colonne + colonna;
        casella.set(indice, null);
    }

    /** Vero se la casella è vuota. Se è fuori lancia IllegalArgumentException. */
    public boolean isVuota(int riga, int colonna) {
        if(!isDentro(riga, colonna)){
            throw new IllegalArgumentException();
        }

        int indice = riga * this.colonne + colonna;
        if(casella.get(indice) == null){
            return true;
        }
        else{
            return false;
        } // scrivete qui
    }

    /** Vero se nessuna casella è vuota. */
    public boolean isPiena() {
        for(int i = 0; i < this.casella.size(); i++){
            if(casella.get(i) == null){
                return false;
            }
        }
        return true; // scrivete qui
    }

    /**
     * I valori della riga, da sinistra a destra, con null per le caselle vuote. È una lista nuova: se poi
     * cambia la griglia, la lista non cambia; e se la lista si lascia cambiare, cambiarla non cambia la
     * griglia. Se la riga è fuori lancia IllegalArgumentException.
     */
    public List<T> riga(int riga) {
        if(riga < 0 || riga >= this.righe){
            throw new IllegalArgumentException();
        }
        List<T> valoriRiga = new ArrayList<>();
        for(int i = 0; i < this.colonne; i++){
            int indice = riga * this.colonne + i;
            valoriRiga.add(casella.get(indice));
        }
        return valoriRiga;
        
    }

    /**
     * I valori della colonna, dall'alto in basso, con null per le caselle vuote. È una lista nuova, come
     * per riga. Se la colonna è fuori lancia IllegalArgumentException.
     */
    public List<T> colonna(int colonna) {
       if(colonna < 0 || colonna >= this.colonne){
            throw new IllegalArgumentException();
        }
        List<T> valoriColonna = new ArrayList<>();
        for(int i = 0; i < this.righe; i++){
            int indice = i * this.colonne + colonna;
            valoriColonna.add(casella.get(indice));
        }
        return valoriColonna;
    }

    /**
     * Tutte le linee della griglia, ognuna una lista nuova come per riga (con null per le caselle vuote):
     * prima le righe (dalla 0), poi le colonne (dalla 0); se la griglia è quadrata, poi la diagonale da (0, 0) a
     * (righe - 1, colonne - 1) e quella da (0, colonne - 1) a (righe - 1, 0).
     */
    public List<List<T>> linee() {
        List<List<T>> Arraylinee = new ArrayList<>();
        for (int i = 0; i < this.righe; i++) {
            Arraylinee.add(riga(i));
        }
        for (int i = 0; i < this.colonne; i++) {
            Arraylinee.add(colonna(i));
        }
        if(this.righe == this.colonne){
            List<T> diagonale1 = new ArrayList<>();
            List<T> diagonale2 = new ArrayList<>();
            for (int i = 0; i < this.righe; i++) {
                diagonale1.add(casella.get(i * this.colonne + i));
                diagonale2.add(casella.get(i * this.colonne + (this.colonne - 1 - i)));
            }
            Arraylinee.add(diagonale1);
            Arraylinee.add(diagonale2);
        }
        return Arraylinee; // scrivete qui
    }

    /**
     * Il tris: guarda le linee nell'ordine di linee() e restituisce il valore della prima linea piena di valori
     * uguali (equals): ogni casella della linea è piena, e il suo valore è uguale a quello della prima casella.
     * Se nessuna linea è così, restituisce null.
     * Promette: non cambia la griglia.
     * Esempio: in una Griglia<Segno>, tris() è il segno che ha fatto tris, o null se nessuno l'ha fatto.
     */
    public T tris() {
        List<List<T>> tutteLinee = linee();
        for (List<T> linea : tutteLinee) {
            boolean uguali = true;
            if(linea.contains(null)){
                continue;
            }
            T primo = linea.get(0);
            for(int j = 1; j < linea.size(); j++){
                if (!primo.equals(linea.get(j))) {
                    uguali = false;
                    break;
                }
            }
            if(uguali){
                return primo;
            }
        }
        return null;
    }


    /** La griglia riga per riga, con un punto per le caselle vuote e i valori scritti con il loro toString. */
    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int r = 0; r < getRighe(); r++) {
            for (int c = 0; c < getColonne(); c++) {
                T x = get(r, c);
                s.append(c == 0 ? "" : " ").append(x == null ? "." : x.toString());
            }
            s.append("\n");
        }
        return s.toString();
    }
}
