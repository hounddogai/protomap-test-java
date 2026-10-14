package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentTest {
    @Test
    void startsInCreated() {
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        assertEquals(CappedAllocationAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        try {
            item.moveTo(CappedAllocationAdjustmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedAllocationAdjustmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        item.setStatus(CappedAllocationAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedAllocationAdjustmentStatus.CREATED), "move");
    }
}
