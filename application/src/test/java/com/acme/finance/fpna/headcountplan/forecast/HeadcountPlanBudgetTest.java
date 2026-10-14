package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetTest {
    @Test
    void startsInRequested() {
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("code-192", "name-90");
        assertEquals(HeadcountPlanBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("code-192", "name-90");
        try {
            item.moveTo(HeadcountPlanBudgetStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanBudgetStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("code-192", "name-90");
        item.setStatus(HeadcountPlanBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanBudgetStatus.REQUESTED), "move");
    }
}
