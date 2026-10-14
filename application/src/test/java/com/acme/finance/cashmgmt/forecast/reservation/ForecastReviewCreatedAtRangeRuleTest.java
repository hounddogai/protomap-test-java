package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastReviewCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ForecastReviewCreatedAtRangeRule rule = new ForecastReviewCreatedAtRangeRule(32, 255);
        ForecastReview item = ForecastReviews.newForecastReview("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
