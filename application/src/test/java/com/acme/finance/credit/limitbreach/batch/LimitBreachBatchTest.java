package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBatchTest {
    @Test
    void startsInRequested() {
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("code-272", "name-186");
        assertEquals(LimitBreachBatchStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("code-272", "name-186");
        try {
            item.moveTo(LimitBreachBatchStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachBatchStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("code-272", "name-186");
        item.setStatus(LimitBreachBatchStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachBatchStatus.REQUESTED), "move");
    }
}
