package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReservationTest {
    @Test
    void startsInProposed() {
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("code-168", "name-854");
        assertEquals(WithholdingReservationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("code-168", "name-854");
        try {
            item.moveTo(WithholdingReservationStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingReservationStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("code-168", "name-854");
        item.setStatus(WithholdingReservationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingReservationStatus.PROPOSED), "move");
    }
}
