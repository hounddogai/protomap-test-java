package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedSpendLimitReviewTest {
    @Test
    void startsInOpen() {
        CappedSpendLimitReview item = CappedSpendLimitReviews.newCappedSpendLimitReview("code-268", "label-79");
        assertEquals(CappedSpendLimitReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedSpendLimitReview item = CappedSpendLimitReviews.newCappedSpendLimitReview("code-268", "label-79");
        try {
            item.moveTo(CappedSpendLimitReviewStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedSpendLimitReviewStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedSpendLimitReview item = CappedSpendLimitReviews.newCappedSpendLimitReview("code-268", "label-79");
        item.setStatus(CappedSpendLimitReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedSpendLimitReviewStatus.OPEN), "move");
    }
}
