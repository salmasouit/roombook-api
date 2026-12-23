package ma.insea.roombook;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class ReservationTest {

    @Test
    void creneauxConsecutifsNeSeChevauchentPas() {
        Salle salle = new Salle("Salle 12", 40);
        LocalDateTime dix = LocalDateTime.of(2026, 12, 14, 10, 0);
        Reservation matin = new Reservation(salle, "Amine", dix, dix.plusHours(2), 10);
        Reservation midi = new Reservation(salle, "Salma", dix.plusHours(2), dix.plusHours(4), 10);
        // 10h-12h puis 12h-14h : la salle est libérée à 12h, aucun conflit
        assertFalse(matin.chevauche(midi));
        assertFalse(midi.chevauche(matin));
    }
}