// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;   // vi servirà

/**
 * Una partita di Ultimate Tris: nove tris piccoli dentro un tris grande, 3 × 3.
 * Una casella si indica con quattro numeri da 0 a 2: rigaGrande e colonnaGrande dicono il tris
 * piccolo, riga e colonna la casella dentro il tris piccolo (dall'alto e da sinistra).
 *
 * Le regole:
 * 1. Comincia X; poi si gioca a turno. Si gioca in una casella vuota.
 * 2. La casella in cui si gioca manda l'altro nel tris piccolo nella stessa posizione: chi gioca
 *    nella casella (riga, colonna) di un tris piccolo manda l'avversario nel tris piccolo
 *    (riga, colonna) del tris grande. Alla prima mossa si gioca dove si vuole.
 * 3. Un tris piccolo lo vince chi ci fa tris per primo; da quel momento lì non si gioca più.
 *    Un tris piccolo pieno senza tris non lo vince nessuno.
 * 4. Se il tris piccolo dove si è mandati è già vinto o pieno, si gioca in qualunque tris piccolo
 *    non vinto e non pieno.
 * 5. Vince la partita chi vince tre tris piccoli in fila (riga, colonna o diagonale del tris grande):
 *    lì la partita finisce, e non si gioca più.
 *    Se non resta nessuna mossa possibile e nessuno ha vinto, la partita finisce pari.
 */
public class UltimateTris {

    private final Griglia<Griglia<Segno>> grande;
    private Segno turno;

    // -1, -1 significa che si può giocare in qualsiasi tris piccolo aperto.
    private int rigaObbligata;
    private int colonnaObbligata;

    /** Una partita nuova: tutte le caselle vuote, tocca a X, si gioca dove si vuole. */
    public UltimateTris() {
        grande = new Griglia<>(3, 3);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grande.metti(r, c, new Griglia<>(3, 3));
            }
        }

        turno = Segno.X;
        rigaObbligata = -1;
        colonnaObbligata = -1;
    }

    /** Chi deve giocare adesso: X o O. */
    public Segno getTurno() {
        return turno;
    }

    /** Il segno nella casella, o null se è vuota. */
    public Segno get(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (rigaGrande < 0 || rigaGrande > 2 ||
            colonnaGrande < 0 || colonnaGrande > 2 ||
            riga < 0 || riga > 2 ||
            colonna < 0 || colonna > 2) {
            throw new IllegalArgumentException();
        }

        return grande.get(rigaGrande, colonnaGrande).get(riga, colonna);
    }

    /** Chi ha vinto il tris piccolo, o null se non l'ha vinto nessuno. */
    public Segno getVincitore(int rigaGrande, int colonnaGrande) {
        return grande.get(rigaGrande, colonnaGrande).tris();
    }

    /** Chi ha vinto la partita, o null se non l'ha vinta nessuno. */
    public Segno getVincitore() {
        Griglia<Segno> vincitori = new Griglia<>(3, 3);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = getVincitore(r, c);

                if (s != null) {
                    vincitori.metti(r, c, s);
                }
            }
        }

        return vincitori.tris();
    }

    /** Vero se la partita è finita. */
    public boolean isFinita() {
        if (getVincitore() != null) {
            return true;
        }

        for (Griglia<Segno> piccola : grande) {
            if (aperta(piccola)) {
                return false;
            }
        }

        return true;
    }

    /** Vero se il tris piccolo non è vinto e non è pieno. */
    private boolean aperta(Griglia<Segno> piccola) {
        return piccola.tris() == null && !piccola.isPiena();
    }

    /**
     * Vero se chi ha il turno può giocare in quella casella.
     */
    public boolean isValida(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (isFinita() ||
            rigaGrande < 0 || rigaGrande > 2 ||
            colonnaGrande < 0 || colonnaGrande > 2 ||
            riga < 0 || riga > 2 ||
            colonna < 0 || colonna > 2) {
            return false;
        }

        // Verifica se esiste ancora il vincolo sul tris obbligatorio.
        boolean obbligoAttivo = false;

        if (rigaObbligata != -1) {
            Griglia<Segno> obbligata = grande.get(rigaObbligata, colonnaObbligata);
            obbligoAttivo = aperta(obbligata);
        }

        // Se il tris obbligatorio è ancora aperto,
        // bisogna giocare proprio lì.
        if (obbligoAttivo &&
            (rigaGrande != rigaObbligata ||
             colonnaGrande != colonnaObbligata)) {
            return false;
        }

        Griglia<Segno> target = grande.get(rigaGrande, colonnaGrande);

        // Il tris piccolo deve essere aperto
        // e la casella scelta deve essere vuota.
        if (!aperta(target) || target.get(riga, colonna) != null) {
            return false;
        }

        return true;
    }

    /**
     * Mette il segno di chi ha il turno nella casella
     * e passa il turno all'altro.
     */
    public void gioca(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!isValida(rigaGrande, colonnaGrande, riga, colonna)) {
            throw new IllegalArgumentException("Mossa non valida");
        }

        grande.get(rigaGrande, colonnaGrande).metti(riga, colonna, turno);

        // La casella giocata determina il tris piccolo
        // in cui dovrà giocare l'avversario.
        rigaObbligata = riga;
        colonnaObbligata = colonna;

        // Passaggio del turno.
        if (turno == Segno.X) {
            turno = Segno.O;
        } else {
            turno = Segno.X;
        }
    }
}