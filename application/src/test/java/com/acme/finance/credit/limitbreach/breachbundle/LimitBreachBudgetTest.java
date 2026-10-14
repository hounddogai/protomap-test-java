package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBudgetTest {
    @Test
    void startsInPlanned() {
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("code-514", "label-923");
        assertEquals(LimitBreachBudgetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("code-514", "label-923");
        try {
            item.moveTo(LimitBreachBudgetStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachBudgetStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("code-514", "label-923");
        item.setStatus(LimitBreachBudgetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachBudgetStatus.PLANNED), "move");
    }
}
