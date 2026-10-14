package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPerformanceObligationReviewTest {
    @Test
    void startsInOpen() {
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("code-550", "title-598");
        assertEquals(TieredPerformanceObligationReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("code-550", "title-598");
        try {
            item.moveTo(TieredPerformanceObligationReviewStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPerformanceObligationReviewStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("code-550", "title-598");
        item.setStatus(TieredPerformanceObligationReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPerformanceObligationReviewStatus.OPEN), "move");
    }
}
