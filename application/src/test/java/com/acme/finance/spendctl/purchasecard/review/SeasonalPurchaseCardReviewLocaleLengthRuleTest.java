package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardReviewLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        SeasonalPurchaseCardReviewLocaleLengthRule rule = new SeasonalPurchaseCardReviewLocaleLengthRule(3600);
        SeasonalPurchaseCardReview item = SeasonalPurchaseCardReviews.newSeasonalPurchaseCardReview("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
