package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultForecastReviewTitleLengthRule rule = new DefaultForecastReviewTitleLengthRule(86400);
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
