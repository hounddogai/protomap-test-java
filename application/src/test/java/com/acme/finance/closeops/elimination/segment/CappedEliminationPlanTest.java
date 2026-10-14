package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanTest {
    @Test
    void startsInIdle() {
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("code-250", "name-215");
        assertEquals(CappedEliminationPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("code-250", "name-215");
        try {
            item.moveTo(CappedEliminationPlanStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedEliminationPlanStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("code-250", "name-215");
        item.setStatus(CappedEliminationPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedEliminationPlanStatus.IDLE), "move");
    }
}
