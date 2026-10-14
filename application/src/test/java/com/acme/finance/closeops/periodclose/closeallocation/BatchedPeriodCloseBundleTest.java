package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseBundleTest {
    @Test
    void startsInIdle() {
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("code-292", "label-206");
        assertEquals(BatchedPeriodCloseBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("code-292", "label-206");
        try {
            item.moveTo(BatchedPeriodCloseBundleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPeriodCloseBundleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedPeriodCloseBundle item = BatchedPeriodCloseBundles.newBatchedPeriodCloseBundle("code-292", "label-206");
        item.setStatus(BatchedPeriodCloseBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPeriodCloseBundleStatus.IDLE), "move");
    }
}
