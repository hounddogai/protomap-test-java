package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTaxReturnReservationTest {
    @Test
    void startsInPlanned() {
        RollingTaxReturnReservation item = RollingTaxReturnReservations.newRollingTaxReturnReservation("code-647", "name-566");
        assertEquals(RollingTaxReturnReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RollingTaxReturnReservation item = RollingTaxReturnReservations.newRollingTaxReturnReservation("code-647", "name-566");
        try {
            item.moveTo(RollingTaxReturnReservationStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingTaxReturnReservationStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingTaxReturnReservation item = RollingTaxReturnReservations.newRollingTaxReturnReservation("code-647", "name-566");
        item.setStatus(RollingTaxReturnReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingTaxReturnReservationStatus.PLANNED), "move");
    }
}
