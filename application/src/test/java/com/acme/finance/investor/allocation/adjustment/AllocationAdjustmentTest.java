package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentTest {
    @Test
    void startsInNew() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-146", "label-38");
        assertEquals(AllocationAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-146", "label-38");
        try {
            item.moveTo(AllocationAdjustmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAdjustmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-146", "label-38");
        item.setStatus(AllocationAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAdjustmentStatus.NEW), "move");
    }
}
