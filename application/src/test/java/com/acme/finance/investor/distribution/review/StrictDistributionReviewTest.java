package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewTest {
    @Test
    void startsInNew() {
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("code-175", "label-992");
        assertEquals(StrictDistributionReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("code-175", "label-992");
        try {
            item.moveTo(StrictDistributionReviewStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDistributionReviewStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("code-175", "label-992");
        item.setStatus(StrictDistributionReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDistributionReviewStatus.NEW), "move");
    }
}
