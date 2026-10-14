package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBudgetTest {
    @Test
    void startsInDraft() {
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("code-370", "name-65");
        assertEquals(PlanVersionBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("code-370", "name-65");
        try {
            item.moveTo(PlanVersionBudgetStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionBudgetStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("code-370", "name-65");
        item.setStatus(PlanVersionBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionBudgetStatus.DRAFT), "move");
    }
}
