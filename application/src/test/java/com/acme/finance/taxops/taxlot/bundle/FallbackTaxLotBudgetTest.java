package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetTest {
    @Test
    void startsInDraft() {
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        assertEquals(FallbackTaxLotBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        try {
            item.moveTo(FallbackTaxLotBudgetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTaxLotBudgetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        item.setStatus(FallbackTaxLotBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTaxLotBudgetStatus.DRAFT), "move");
    }
}
