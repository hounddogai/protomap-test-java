package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBudgetTest {
    @Test
    void startsInIdle() {
        NavBudget item = NavBudgets.newNavBudget("code-226", "title-60");
        assertEquals(NavBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        NavBudget item = NavBudgets.newNavBudget("code-226", "title-60");
        try {
            item.moveTo(NavBudgetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavBudgetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        NavBudget item = NavBudgets.newNavBudget("code-226", "title-60");
        item.setStatus(NavBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavBudgetStatus.IDLE), "move");
    }
}
