package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLimitBreachAdjustmentTest {
    @Test
    void startsInIdle() {
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("code-950", "title-118");
        assertEquals(BatchedLimitBreachAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("code-950", "title-118");
        try {
            item.moveTo(BatchedLimitBreachAdjustmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedLimitBreachAdjustmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("code-950", "title-118");
        item.setStatus(BatchedLimitBreachAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedLimitBreachAdjustmentStatus.IDLE), "move");
    }
}
