package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentTest {
    @Test
    void startsInPlanned() {
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("code-841", "label-328");
        assertEquals(FallbackReconciliationAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("code-841", "label-328");
        try {
            item.moveTo(FallbackReconciliationAdjustmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackReconciliationAdjustmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("code-841", "label-328");
        item.setStatus(FallbackReconciliationAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackReconciliationAdjustmentStatus.PLANNED), "move");
    }
}
