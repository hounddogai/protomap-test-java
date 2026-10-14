package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolBudgetTest {
    @Test
    void startsInOpen() {
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        assertEquals(PoolBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        try {
            item.moveTo(PoolBudgetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolBudgetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        item.setStatus(PoolBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolBudgetStatus.OPEN), "move");
    }
}
