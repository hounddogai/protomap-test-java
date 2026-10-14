package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReviewThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AccrualReviewThresholdRangeRule rule = new AccrualReviewThresholdRangeRule(1.4, 422.9);
        AccrualReview item = AccrualReviews.newAccrualReview("x", "y");
        item.setThreshold(424.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
