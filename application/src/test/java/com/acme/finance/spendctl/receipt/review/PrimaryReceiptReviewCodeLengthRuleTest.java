package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryReceiptReviewCodeLengthRule rule = new PrimaryReceiptReviewCodeLengthRule(86400);
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
