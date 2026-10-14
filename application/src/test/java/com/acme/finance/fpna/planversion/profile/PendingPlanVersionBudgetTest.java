package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetTest {
    @Test
    void startsInIdle() {
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("code-828", "title-801");
        assertEquals(PendingPlanVersionBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("code-828", "title-801");
        try {
            item.moveTo(PendingPlanVersionBudgetStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPlanVersionBudgetStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("code-828", "title-801");
        item.setStatus(PendingPlanVersionBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPlanVersionBudgetStatus.IDLE), "move");
    }
}
