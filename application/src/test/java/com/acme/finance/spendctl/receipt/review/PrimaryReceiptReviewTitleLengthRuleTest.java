package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryReceiptReviewTitleLengthRule rule = new PrimaryReceiptReviewTitleLengthRule(3600);
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
