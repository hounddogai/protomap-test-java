package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewTest {
    @Test
    void startsInCreated() {
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        assertEquals(DefaultForecastReviewStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        try {
            item.moveTo(DefaultForecastReviewStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultForecastReviewStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        item.setStatus(DefaultForecastReviewStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultForecastReviewStatus.CREATED), "move");
    }
}
