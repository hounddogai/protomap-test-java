package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBatchTest {
    @Test
    void startsInRequested() {
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("code-705", "title-199");
        assertEquals(ReconciliationBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("code-705", "title-199");
        try {
            item.moveTo(ReconciliationBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("code-705", "title-199");
        item.setStatus(ReconciliationBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationBatchStatus.REQUESTED), "move");
    }
}
