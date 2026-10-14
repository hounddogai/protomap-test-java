package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotTest {
    @Test
    void startsInIdle() {
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        assertEquals(BatchedSpendLimitSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        try {
            item.moveTo(BatchedSpendLimitSlotStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedSpendLimitSlotStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        item.setStatus(BatchedSpendLimitSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedSpendLimitSlotStatus.IDLE), "move");
    }
}
