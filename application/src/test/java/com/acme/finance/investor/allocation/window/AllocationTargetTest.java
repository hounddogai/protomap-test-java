package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationTargetTest {
    @Test
    void startsInCreated() {
        AllocationTarget item = AllocationTargets.newAllocationTarget("code-142", "label-171");
        assertEquals(AllocationTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AllocationTarget item = AllocationTargets.newAllocationTarget("code-142", "label-171");
        try {
            item.moveTo(AllocationTargetStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationTargetStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationTarget item = AllocationTargets.newAllocationTarget("code-142", "label-171");
        item.setStatus(AllocationTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationTargetStatus.CREATED), "move");
    }
}
