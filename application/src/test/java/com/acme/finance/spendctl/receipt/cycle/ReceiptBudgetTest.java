package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBudgetTest {
    @Test
    void startsInRequested() {
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("code-600", "label-4");
        assertEquals(ReceiptBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("code-600", "label-4");
        try {
            item.moveTo(ReceiptBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("code-600", "label-4");
        item.setStatus(ReceiptBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptBudgetStatus.REQUESTED), "move");
    }
}
