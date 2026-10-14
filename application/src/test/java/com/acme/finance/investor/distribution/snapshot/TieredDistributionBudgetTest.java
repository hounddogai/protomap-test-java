package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetTest {
    @Test
    void startsInNew() {
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        assertEquals(TieredDistributionBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        try {
            item.moveTo(TieredDistributionBudgetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredDistributionBudgetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        item.setStatus(TieredDistributionBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredDistributionBudgetStatus.NEW), "move");
    }
}
