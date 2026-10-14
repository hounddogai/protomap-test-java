package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetTest {
    @Test
    void startsInOpen() {
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("code-610", "name-716");
        assertEquals(RollingPerformanceObligationBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("code-610", "name-716");
        try {
            item.moveTo(RollingPerformanceObligationBudgetStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPerformanceObligationBudgetStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("code-610", "name-716");
        item.setStatus(RollingPerformanceObligationBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPerformanceObligationBudgetStatus.OPEN), "move");
    }
}
