package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PurchaseCardReviewRequiredNameRule rule = new PurchaseCardReviewRequiredNameRule("purchase card review needs an entry");
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
