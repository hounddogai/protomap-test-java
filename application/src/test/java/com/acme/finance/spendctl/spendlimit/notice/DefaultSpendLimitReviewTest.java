package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSpendLimitReviewTest {
    @Test
    void startsInPlanned() {
        DefaultSpendLimitReview item = DefaultSpendLimitReviews.newDefaultSpendLimitReview("code-611", "name-605");
        assertEquals(DefaultSpendLimitReviewStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultSpendLimitReview item = DefaultSpendLimitReviews.newDefaultSpendLimitReview("code-611", "name-605");
        try {
            item.moveTo(DefaultSpendLimitReviewStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultSpendLimitReviewStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultSpendLimitReview item = DefaultSpendLimitReviews.newDefaultSpendLimitReview("code-611", "name-605");
        item.setStatus(DefaultSpendLimitReviewStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultSpendLimitReviewStatus.PLANNED), "move");
    }
}
