package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationTest {
    @Test
    void startsInNew() {
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        assertEquals(AdaptiveReconciliationReservationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        try {
            item.moveTo(AdaptiveReconciliationReservationStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveReconciliationReservationStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("code-151", "title-190");
        item.setStatus(AdaptiveReconciliationReservationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveReconciliationReservationStatus.NEW), "move");
    }
}
