package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPlanTest {
    @Test
    void startsInIdle() {
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("code-842", "name-297");
        assertEquals(ReconciliationPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("code-842", "name-297");
        try {
            item.moveTo(ReconciliationPlanStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationPlanStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("code-842", "name-297");
        item.setStatus(ReconciliationPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationPlanStatus.IDLE), "move");
    }
}
