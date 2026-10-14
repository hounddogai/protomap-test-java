package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PrimaryReceiptReviewCreatedAtRangeRule rule = new PrimaryReceiptReviewCreatedAtRangeRule(255, 1000);
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
