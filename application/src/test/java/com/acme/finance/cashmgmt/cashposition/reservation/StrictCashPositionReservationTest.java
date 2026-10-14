package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCashPositionReservationTest {
    @Test
    void startsInPlanned() {
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("code-310", "label-77");
        assertEquals(StrictCashPositionReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("code-310", "label-77");
        try {
            item.moveTo(StrictCashPositionReservationStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCashPositionReservationStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("code-310", "label-77");
        item.setStatus(StrictCashPositionReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCashPositionReservationStatus.PLANNED), "move");
    }
}
