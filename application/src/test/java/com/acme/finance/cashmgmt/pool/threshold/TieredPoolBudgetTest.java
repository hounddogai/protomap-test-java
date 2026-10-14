package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolBudgetTest {
    @Test
    void startsInProposed() {
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("code-210", "title-60");
        assertEquals(TieredPoolBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("code-210", "title-60");
        try {
            item.moveTo(TieredPoolBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPoolBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("code-210", "title-60");
        item.setStatus(TieredPoolBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPoolBudgetStatus.PROPOSED), "move");
    }
}
