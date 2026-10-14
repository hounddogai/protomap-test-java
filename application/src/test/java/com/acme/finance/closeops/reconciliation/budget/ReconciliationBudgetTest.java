package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetTest {
    @Test
    void startsInRequested() {
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        assertEquals(ReconciliationBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        try {
            item.moveTo(ReconciliationBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        item.setStatus(ReconciliationBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationBudgetStatus.REQUESTED), "move");
    }
}
