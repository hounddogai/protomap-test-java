package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardBudgetTest {
    @Test
    void startsInNew() {
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("code-622", "label-593");
        assertEquals(PurchaseCardBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("code-622", "label-593");
        try {
            item.moveTo(PurchaseCardBudgetStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardBudgetStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("code-622", "label-593");
        item.setStatus(PurchaseCardBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardBudgetStatus.NEW), "move");
    }
}
