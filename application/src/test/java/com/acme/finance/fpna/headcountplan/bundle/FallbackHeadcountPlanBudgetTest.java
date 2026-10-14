package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetTest {
    @Test
    void startsInDraft() {
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("code-193", "title-583");
        assertEquals(FallbackHeadcountPlanBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("code-193", "title-583");
        try {
            item.moveTo(FallbackHeadcountPlanBudgetStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackHeadcountPlanBudgetStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("code-193", "title-583");
        item.setStatus(FallbackHeadcountPlanBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackHeadcountPlanBudgetStatus.DRAFT), "move");
    }
}
