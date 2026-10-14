package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        DefaultForecastReviewMarginRangeRule rule = new DefaultForecastReviewMarginRangeRule(2.5, 1573.0);
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("x", "y");
        item.setMargin(1574.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
