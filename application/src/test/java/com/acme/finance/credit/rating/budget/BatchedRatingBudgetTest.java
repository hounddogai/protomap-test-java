package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedRatingBudgetTest {
    @Test
    void startsInRequested() {
        BatchedRatingBudget item = BatchedRatingBudgets.newBatchedRatingBudget("code-165", "label-630");
        assertEquals(BatchedRatingBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BatchedRatingBudget item = BatchedRatingBudgets.newBatchedRatingBudget("code-165", "label-630");
        try {
            item.moveTo(BatchedRatingBudgetStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedRatingBudgetStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedRatingBudget item = BatchedRatingBudgets.newBatchedRatingBudget("code-165", "label-630");
        item.setStatus(BatchedRatingBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedRatingBudgetStatus.REQUESTED), "move");
    }
}
