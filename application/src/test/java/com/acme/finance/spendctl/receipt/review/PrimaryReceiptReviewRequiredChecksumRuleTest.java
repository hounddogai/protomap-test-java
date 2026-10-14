package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptReviewRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PrimaryReceiptReviewRequiredChecksumRule rule = new PrimaryReceiptReviewRequiredChecksumRule("primary receipt review needs a value");
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
