package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationTest {
    @Test
    void startsInNew() {
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("code-631", "name-412");
        assertEquals(PlanVersionAllocationStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("code-631", "name-412");
        try {
            item.moveTo(PlanVersionAllocationStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionAllocationStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("code-631", "name-412");
        item.setStatus(PlanVersionAllocationStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionAllocationStatus.NEW), "move");
    }
}
