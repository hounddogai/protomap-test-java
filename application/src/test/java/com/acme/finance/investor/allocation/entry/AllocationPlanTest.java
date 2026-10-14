package com.acme.finance.investor.allocation.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPlanTest {
    @Test
    void startsInCreated() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-369", "title-194");
        assertEquals(AllocationPlanStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-369", "title-194");
        try {
            item.moveTo(AllocationPlanStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationPlanStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-369", "title-194");
        item.setStatus(AllocationPlanStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationPlanStatus.CREATED), "move");
    }
}
