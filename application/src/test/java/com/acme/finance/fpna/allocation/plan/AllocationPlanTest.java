package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPlanTest {
    @Test
    void startsInNew() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        assertEquals(AllocationPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        try {
            item.moveTo(AllocationPlanStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationPlanStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        item.setStatus(AllocationPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationPlanStatus.NEW), "move");
    }
}
