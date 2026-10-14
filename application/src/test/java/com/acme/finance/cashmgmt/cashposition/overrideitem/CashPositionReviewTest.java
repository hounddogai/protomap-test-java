package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionReviewTest {
    @Test
    void startsInPlanned() {
        CashPositionReview item = CashPositionReviews.newCashPositionReview("code-722", "title-592");
        assertEquals(CashPositionReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CashPositionReview item = CashPositionReviews.newCashPositionReview("code-722", "title-592");
        try {
            item.moveTo(CashPositionReviewStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionReviewStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CashPositionReview item = CashPositionReviews.newCashPositionReview("code-722", "title-592");
        item.setStatus(CashPositionReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionReviewStatus.PLANNED), "move");
    }
}
