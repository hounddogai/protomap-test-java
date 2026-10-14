package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastReviewMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PrimaryForecastReviewMinimumRangeRule rule = new PrimaryForecastReviewMinimumRangeRule(5.0, 1231.1);
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("x", "y");
        item.setMinimum(1232.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
