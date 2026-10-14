package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitReviewTest {
    @Test
    void startsInCreated() {
        SpendLimitReview item = SpendLimitReviews.newSpendLimitReview("code-185", "label-940");
        assertEquals(SpendLimitReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SpendLimitReview item = SpendLimitReviews.newSpendLimitReview("code-185", "label-940");
        try {
            item.moveTo(SpendLimitReviewStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitReviewStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SpendLimitReview item = SpendLimitReviews.newSpendLimitReview("code-185", "label-940");
        item.setStatus(SpendLimitReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitReviewStatus.CREATED), "move");
    }
}
