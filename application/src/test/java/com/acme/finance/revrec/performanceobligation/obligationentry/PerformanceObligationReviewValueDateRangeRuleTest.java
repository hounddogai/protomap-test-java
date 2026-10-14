package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PerformanceObligationReviewValueDateRangeRule rule = new PerformanceObligationReviewValueDateRangeRule(32, 64);
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
