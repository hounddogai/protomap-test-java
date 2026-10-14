package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastReviewTest {
    @Test
    void startsInIdle() {
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("code-118", "title-543");
        assertEquals(PrimaryForecastReviewStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("code-118", "title-543");
        try {
            item.moveTo(PrimaryForecastReviewStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryForecastReviewStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("code-118", "title-543");
        item.setStatus(PrimaryForecastReviewStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryForecastReviewStatus.IDLE), "move");
    }
}
