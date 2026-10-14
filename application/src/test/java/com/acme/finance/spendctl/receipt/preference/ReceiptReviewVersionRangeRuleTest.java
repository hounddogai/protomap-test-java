package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptReviewVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ReceiptReviewVersionRangeRule rule = new ReceiptReviewVersionRangeRule(16, 86400);
        ReceiptReview item = ReceiptReviews.newReceiptReview("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
