package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavReviewAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        NavReviewAttemptsRangeRule rule = new NavReviewAttemptsRangeRule(32, 3600);
        NavReview item = NavReviews.newNavReview("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
