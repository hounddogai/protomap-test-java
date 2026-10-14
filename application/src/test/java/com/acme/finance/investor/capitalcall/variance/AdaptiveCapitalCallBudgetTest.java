package com.acme.finance.investor.capitalcall.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallBudgetTest {
    @Test
    void startsInOpen() {
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("code-505", "name-142");
        assertEquals(AdaptiveCapitalCallBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("code-505", "name-142");
        try {
            item.moveTo(AdaptiveCapitalCallBudgetStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCapitalCallBudgetStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveCapitalCallBudget item = AdaptiveCapitalCallBudgets.newAdaptiveCapitalCallBudget("code-505", "name-142");
        item.setStatus(AdaptiveCapitalCallBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCapitalCallBudgetStatus.OPEN), "move");
    }
}
