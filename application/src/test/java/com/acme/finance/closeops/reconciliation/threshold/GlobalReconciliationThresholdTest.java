package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalReconciliationThresholdTest {
    @Test
    void startsInRequested() {
        GlobalReconciliationThreshold item = GlobalReconciliationThresholds.newGlobalReconciliationThreshold("code-47", "label-886");
        assertEquals(GlobalReconciliationThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalReconciliationThreshold item = GlobalReconciliationThresholds.newGlobalReconciliationThreshold("code-47", "label-886");
        try {
            item.moveTo(GlobalReconciliationThresholdStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalReconciliationThresholdStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalReconciliationThreshold item = GlobalReconciliationThresholds.newGlobalReconciliationThreshold("code-47", "label-886");
        item.setStatus(GlobalReconciliationThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalReconciliationThresholdStatus.REQUESTED), "move");
    }
}
