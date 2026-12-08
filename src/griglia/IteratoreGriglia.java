package griglia;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class IteratoreGriglia<T> implements Iterator<T> {
    private final Griglia<T> griglia;
    private int riga = 0;
    private int colonna = 0;

    public IteratoreGriglia(Griglia<T> griglia) {
        this.griglia = griglia;
        prossimo();
    }

    @Override 
    public boolean hasNext() {
        return riga < griglia.getRighe();
    }

    @Override 
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Non cè un elemento successivo");
        }
        T x = griglia.get(riga, colonna);
        colonna++;
        if (colonna == griglia.getColonne()) {
            colonna = 0;
            riga++;
        }
        prossimo();
        return x;
    }

    private void prossimo() {
        for (int r = riga; r < griglia.getRighe(); r++) {
            for (int c = colonna; c < griglia.getColonne(); c++) {
                if (!griglia.isVuota(r, c)) {
                    riga = r;
                    colonna = c;
                    return;
                }
            }
            colonna = 0;
        }
        riga = griglia.getRighe();
    }
}
