package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendReviewAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        VendorSpendReviewAttemptsRangeRule rule = new VendorSpendReviewAttemptsRangeRule(32, 32);
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("x", "y");
        item.setAttempts(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
