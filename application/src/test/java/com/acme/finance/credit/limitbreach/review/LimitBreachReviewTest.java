package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachReviewTest {
    @Test
    void startsInOpen() {
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        assertEquals(LimitBreachReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        try {
            item.moveTo(LimitBreachReviewStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachReviewStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        item.setStatus(LimitBreachReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachReviewStatus.OPEN), "move");
    }
}
