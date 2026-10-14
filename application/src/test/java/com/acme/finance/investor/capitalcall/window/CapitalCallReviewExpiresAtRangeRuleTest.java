package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallReviewExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        CapitalCallReviewExpiresAtRangeRule rule = new CapitalCallReviewExpiresAtRangeRule(1000, 1000);
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
