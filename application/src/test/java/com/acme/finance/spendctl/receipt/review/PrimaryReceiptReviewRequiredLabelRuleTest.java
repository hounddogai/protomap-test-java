package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryReceiptReviewRequiredLabelRule rule = new PrimaryReceiptReviewRequiredLabelRule("primary receipt review needs an entry");
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
