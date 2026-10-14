package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalReceiptReservationTest {
    @Test
    void startsInPlanned() {
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        assertEquals(GlobalReceiptReservationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        try {
            item.moveTo(GlobalReceiptReservationStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalReceiptReservationStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("code-496", "label-73");
        item.setStatus(GlobalReceiptReservationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalReceiptReservationStatus.PLANNED), "move");
    }
}
