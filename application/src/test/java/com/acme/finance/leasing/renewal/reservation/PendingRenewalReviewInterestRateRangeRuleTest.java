package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingRenewalReviewInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PendingRenewalReviewInterestRateRangeRule rule = new PendingRenewalReviewInterestRateRangeRule(5.6, 4492.9);
        PendingRenewalReview item = PendingRenewalReviews.newPendingRenewalReview("x", "y");
        item.setInterestRate(4494.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
