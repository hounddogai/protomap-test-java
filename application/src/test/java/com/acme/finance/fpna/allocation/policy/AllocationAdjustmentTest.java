package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentTest {
    @Test
    void startsInOpen() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-979", "name-184");
        assertEquals(AllocationAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-979", "name-184");
        try {
            item.moveTo(AllocationAdjustmentStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAdjustmentStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-979", "name-184");
        item.setStatus(AllocationAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAdjustmentStatus.OPEN), "move");
    }
}
