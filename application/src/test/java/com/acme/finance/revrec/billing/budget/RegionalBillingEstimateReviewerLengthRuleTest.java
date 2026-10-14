package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RegionalBillingEstimateReviewerLengthRule rule = new RegionalBillingEstimateReviewerLengthRule(32);
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
