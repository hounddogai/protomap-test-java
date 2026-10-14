package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionThresholdTest {
    @Test
    void startsInPlanned() {
        BatchedPlanVersionThreshold item = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold("code-92", "label-555");
        assertEquals(BatchedPlanVersionThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        BatchedPlanVersionThreshold item = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold("code-92", "label-555");
        try {
            item.moveTo(BatchedPlanVersionThresholdStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPlanVersionThresholdStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedPlanVersionThreshold item = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold("code-92", "label-555");
        item.setStatus(BatchedPlanVersionThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPlanVersionThresholdStatus.PLANNED), "move");
    }
}
