package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundBudgetTest {
    @Test
    void startsInOpen() {
        FundBudget item = FundBudgets.newFundBudget("code-260", "label-417");
        assertEquals(FundBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        FundBudget item = FundBudgets.newFundBudget("code-260", "label-417");
        try {
            item.moveTo(FundBudgetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundBudgetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FundBudget item = FundBudgets.newFundBudget("code-260", "label-417");
        item.setStatus(FundBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundBudgetStatus.OPEN), "move");
    }
}
