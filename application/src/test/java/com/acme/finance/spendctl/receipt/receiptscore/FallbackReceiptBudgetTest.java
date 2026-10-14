package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReceiptBudgetTest {
    @Test
    void startsInOpen() {
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("code-693", "label-229");
        assertEquals(FallbackReceiptBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("code-693", "label-229");
        try {
            item.moveTo(FallbackReceiptBudgetStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackReceiptBudgetStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("code-693", "label-229");
        item.setStatus(FallbackReceiptBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackReceiptBudgetStatus.OPEN), "move");
    }
}
