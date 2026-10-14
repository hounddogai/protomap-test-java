package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBudgetTest {
    @Test
    void startsInDraft() {
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        assertEquals(FilingBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        try {
            item.moveTo(FilingBudgetStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingBudgetStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        item.setStatus(FilingBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingBudgetStatus.DRAFT), "move");
    }
}
