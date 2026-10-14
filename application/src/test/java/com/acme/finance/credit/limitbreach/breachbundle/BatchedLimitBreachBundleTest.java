package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachBundleTest {
    @Test
    void startsInIdle() {
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("code-947", "name-584");
        assertEquals(BatchedLimitBreachBundleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("code-947", "name-584");
        try {
            item.moveTo(BatchedLimitBreachBundleStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedLimitBreachBundleStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("code-947", "name-584");
        item.setStatus(BatchedLimitBreachBundleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedLimitBreachBundleStatus.IDLE), "move");
    }
}
