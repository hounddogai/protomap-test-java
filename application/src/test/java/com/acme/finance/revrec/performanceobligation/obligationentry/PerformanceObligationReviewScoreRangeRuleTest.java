package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationReviewScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PerformanceObligationReviewScoreRangeRule rule = new PerformanceObligationReviewScoreRangeRule(4.5, 1031.3);
        PerformanceObligationReview item = PerformanceObligationReviews.newPerformanceObligationReview("x", "y");
        item.setScore(1032.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
