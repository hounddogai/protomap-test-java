package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBaselineTest {
    @Test
    void startsInIdle() {
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("code-423", "name-489");
        assertEquals(ReconciliationBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("code-423", "name-489");
        try {
            item.moveTo(ReconciliationBaselineStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationBaselineStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("code-423", "name-489");
        item.setStatus(ReconciliationBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationBaselineStatus.IDLE), "move");
    }
}
