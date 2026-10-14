package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationReservationTest {
    @Test
    void startsInOpen() {
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("code-539", "name-996");
        assertEquals(ReconciliationReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("code-539", "name-996");
        try {
            item.moveTo(ReconciliationReservationStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationReservationStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("code-539", "name-996");
        item.setStatus(ReconciliationReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationReservationStatus.OPEN), "move");
    }
}
