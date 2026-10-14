package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLimitBreachBudgetTest {
    @Test
    void startsInDraft() {
        GlobalLimitBreachBudget item = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget("code-342", "name-697");
        assertEquals(GlobalLimitBreachBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        GlobalLimitBreachBudget item = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget("code-342", "name-697");
        try {
            item.moveTo(GlobalLimitBreachBudgetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLimitBreachBudgetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalLimitBreachBudget item = GlobalLimitBreachBudgets.newGlobalLimitBreachBudget("code-342", "name-697");
        item.setStatus(GlobalLimitBreachBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLimitBreachBudgetStatus.DRAFT), "move");
    }
}
