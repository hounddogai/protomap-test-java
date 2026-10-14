package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBudgetTest {
    @Test
    void startsInPlanned() {
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        assertEquals(TaxReturnBudgetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        try {
            item.moveTo(TaxReturnBudgetStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnBudgetStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        item.setStatus(TaxReturnBudgetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnBudgetStatus.PLANNED), "move");
    }
}
