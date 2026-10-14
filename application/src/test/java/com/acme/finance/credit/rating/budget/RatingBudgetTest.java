package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBudgetTest {
    @Test
    void startsInNew() {
        RatingBudget item = RatingBudgets.newRatingBudget("code-633", "title-247");
        assertEquals(RatingBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RatingBudget item = RatingBudgets.newRatingBudget("code-633", "title-247");
        try {
            item.moveTo(RatingBudgetStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingBudgetStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RatingBudget item = RatingBudgets.newRatingBudget("code-633", "title-247");
        item.setStatus(RatingBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingBudgetStatus.NEW), "move");
    }
}
