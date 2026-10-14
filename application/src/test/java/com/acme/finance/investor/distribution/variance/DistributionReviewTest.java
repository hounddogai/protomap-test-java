package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionReviewTest {
    @Test
    void startsInOpen() {
        DistributionReview item = DistributionReviews.newDistributionReview("code-203", "title-412");
        assertEquals(DistributionReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DistributionReview item = DistributionReviews.newDistributionReview("code-203", "title-412");
        try {
            item.moveTo(DistributionReviewStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionReviewStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DistributionReview item = DistributionReviews.newDistributionReview("code-203", "title-412");
        item.setStatus(DistributionReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionReviewStatus.OPEN), "move");
    }
}
