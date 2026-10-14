package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRollupTest {
    @Test
    void startsInIdle() {
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("code-413", "label-990");
        assertEquals(ReconciliationRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("code-413", "label-990");
        try {
            item.moveTo(ReconciliationRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("code-413", "label-990");
        item.setStatus(ReconciliationRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationRollupStatus.IDLE), "move");
    }
}
