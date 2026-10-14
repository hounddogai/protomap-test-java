package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentTest {
    @Test
    void startsInNew() {
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("code-851", "title-635");
        assertEquals(ReconciliationAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("code-851", "title-635");
        try {
            item.moveTo(ReconciliationAdjustmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationAdjustmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("code-851", "title-635");
        item.setStatus(ReconciliationAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationAdjustmentStatus.NEW), "move");
    }
}
