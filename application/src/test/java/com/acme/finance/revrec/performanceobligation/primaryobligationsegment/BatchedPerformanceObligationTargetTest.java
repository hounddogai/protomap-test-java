package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPerformanceObligationTargetTest {
    @Test
    void startsInProposed() {
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("code-478", "label-718");
        assertEquals(BatchedPerformanceObligationTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("code-478", "label-718");
        try {
            item.moveTo(BatchedPerformanceObligationTargetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPerformanceObligationTargetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("code-478", "label-718");
        item.setStatus(BatchedPerformanceObligationTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPerformanceObligationTargetStatus.PROPOSED), "move");
    }
}
