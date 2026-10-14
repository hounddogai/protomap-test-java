package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastReviewTest {
    @Test
    void startsInProposed() {
        ForecastReview item = ForecastReviews.newForecastReview("code-262", "label-384");
        assertEquals(ForecastReviewStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ForecastReview item = ForecastReviews.newForecastReview("code-262", "label-384");
        try {
            item.moveTo(ForecastReviewStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastReviewStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ForecastReview item = ForecastReviews.newForecastReview("code-262", "label-384");
        item.setStatus(ForecastReviewStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastReviewStatus.PROPOSED), "move");
    }
}
