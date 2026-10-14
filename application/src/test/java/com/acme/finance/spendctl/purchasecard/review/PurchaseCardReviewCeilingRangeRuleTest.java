package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardReviewCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PurchaseCardReviewCeilingRangeRule rule = new PurchaseCardReviewCeilingRangeRule(9.2, 1755.2);
        PurchaseCardReview item = PurchaseCardReviews.newPurchaseCardReview("x", "y");
        item.setCeiling(1756.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
