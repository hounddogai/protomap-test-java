package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionReservationTest {
    @Test
    void startsInDraft() {
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("code-600", "title-168");
        assertEquals(CashPositionReservationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("code-600", "title-168");
        try {
            item.moveTo(CashPositionReservationStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionReservationStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("code-600", "title-168");
        item.setStatus(CashPositionReservationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionReservationStatus.DRAFT), "move");
    }
}
