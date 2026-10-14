package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptReviewExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ReceiptReviewExposureRangeRule rule = new ReceiptReviewExposureRangeRule(6.9, 3574.2);
        ReceiptReview item = ReceiptReviews.newReceiptReview("x", "y");
        item.setExposure(3575.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
