package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetTest {
    @Test
    void startsInDraft() {
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("code-903", "title-958");
        assertEquals(SeasonalAmortizationBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("code-903", "title-958");
        try {
            item.moveTo(SeasonalAmortizationBudgetStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAmortizationBudgetStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("code-903", "title-958");
        item.setStatus(SeasonalAmortizationBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAmortizationBudgetStatus.DRAFT), "move");
    }
}
