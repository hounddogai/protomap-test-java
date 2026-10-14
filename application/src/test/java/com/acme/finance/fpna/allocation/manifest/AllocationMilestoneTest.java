package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMilestoneTest {
    @Test
    void startsInCreated() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-134", "label-609");
        assertEquals(AllocationMilestoneStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-134", "label-609");
        try {
            item.moveTo(AllocationMilestoneStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationMilestoneStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-134", "label-609");
        item.setStatus(AllocationMilestoneStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationMilestoneStatus.CREATED), "move");
    }
}
