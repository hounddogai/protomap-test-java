package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleTest {
    @Test
    void startsInNew() {
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("code-482", "label-569");
        assertEquals(BatchedReconciliationCycleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("code-482", "label-569");
        try {
            item.moveTo(BatchedReconciliationCycleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedReconciliationCycleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("code-482", "label-569");
        item.setStatus(BatchedReconciliationCycleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedReconciliationCycleStatus.NEW), "move");
    }
}
