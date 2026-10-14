package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBudgetTest {
    @Test
    void startsInNew() {
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        assertEquals(TaxLotBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        try {
            item.moveTo(TaxLotBudgetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotBudgetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        item.setStatus(TaxLotBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotBudgetStatus.NEW), "move");
    }
}
