package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanBudgetTest {
    @Test
    void startsInRequested() {
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("code-604", "label-166");
        assertEquals(PrimaryHeadcountPlanBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("code-604", "label-166");
        try {
            item.moveTo(PrimaryHeadcountPlanBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryHeadcountPlanBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("code-604", "label-166");
        item.setStatus(PrimaryHeadcountPlanBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryHeadcountPlanBudgetStatus.REQUESTED), "move");
    }
}
