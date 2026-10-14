package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultForecastReviewApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        DefaultForecastReviewApprovalLimitRangeRule rule = new DefaultForecastReviewApprovalLimitRangeRule(3.7, 422.0);
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("x", "y");
        item.setApprovalLimit(423.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
