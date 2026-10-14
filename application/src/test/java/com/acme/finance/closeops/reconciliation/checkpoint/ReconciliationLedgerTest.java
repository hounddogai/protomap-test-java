package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationLedgerTest {
    @Test
    void startsInPlanned() {
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("code-157", "name-807");
        assertEquals(ReconciliationLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("code-157", "name-807");
        try {
            item.moveTo(ReconciliationLedgerStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationLedgerStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("code-157", "name-807");
        item.setStatus(ReconciliationLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationLedgerStatus.PLANNED), "move");
    }
}
