package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanTest {
    @Test
    void startsInIdle() {
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("code-554", "title-225");
        assertEquals(BatchedReconciliationPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("code-554", "title-225");
        try {
            item.moveTo(BatchedReconciliationPlanStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedReconciliationPlanStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("code-554", "title-225");
        item.setStatus(BatchedReconciliationPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedReconciliationPlanStatus.IDLE), "move");
    }
}
