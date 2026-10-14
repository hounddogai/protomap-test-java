package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingReceiptReservationTest {
    @Test
    void startsInNew() {
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("code-864", "title-245");
        assertEquals(RollingReceiptReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("code-864", "title-245");
        try {
            item.moveTo(RollingReceiptReservationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingReceiptReservationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("code-864", "title-245");
        item.setStatus(RollingReceiptReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingReceiptReservationStatus.NEW), "move");
    }
}
