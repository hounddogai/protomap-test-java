package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PurchaseCardReviewNameLengthRule rule = new PurchaseCardReviewNameLengthRule(3600);
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
