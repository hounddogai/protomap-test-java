package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMilestoneTest {
    @Test
    void startsInRequested() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        assertEquals(AllocationMilestoneStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        try {
            item.moveTo(AllocationMilestoneStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationMilestoneStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        item.setStatus(AllocationMilestoneStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationMilestoneStatus.REQUESTED), "move");
    }
}
