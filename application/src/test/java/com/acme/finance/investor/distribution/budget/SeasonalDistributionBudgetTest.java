package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalDistributionBudgetTest {
    @Test
    void startsInProposed() {
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("code-573", "title-396");
        assertEquals(SeasonalDistributionBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("code-573", "title-396");
        try {
            item.moveTo(SeasonalDistributionBudgetStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalDistributionBudgetStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalDistributionBudget item = SeasonalDistributionBudgets.newSeasonalDistributionBudget("code-573", "title-396");
        item.setStatus(SeasonalDistributionBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalDistributionBudgetStatus.PROPOSED), "move");
    }
}
