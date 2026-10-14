package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceReservationTest {
    @Test
    void startsInCreated() {
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        assertEquals(VarianceReservationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        try {
            item.moveTo(VarianceReservationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceReservationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VarianceReservation item = VarianceReservations.newVarianceReservation("code-836", "name-642");
        item.setStatus(VarianceReservationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceReservationStatus.CREATED), "move");
    }
}
