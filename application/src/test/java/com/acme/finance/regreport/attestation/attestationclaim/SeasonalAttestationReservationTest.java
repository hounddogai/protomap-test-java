package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationTest {
    @Test
    void startsInPlanned() {
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("code-28", "name-939");
        assertEquals(SeasonalAttestationReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("code-28", "name-939");
        try {
            item.moveTo(SeasonalAttestationReservationStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAttestationReservationStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("code-28", "name-939");
        item.setStatus(SeasonalAttestationReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAttestationReservationStatus.PLANNED), "move");
    }
}
