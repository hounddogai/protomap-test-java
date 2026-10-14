package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptReviewRequiredTitleRule rule = new ReceiptReviewRequiredTitleRule("receipt review needs an entry");
        ReceiptReview item = ReceiptReviews.newReceiptReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
