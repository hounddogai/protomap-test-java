package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavReviewFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        NavReviewFxRateRangeRule rule = new NavReviewFxRateRangeRule(2.0, 3028.1);
        NavReview item = NavReviews.newNavReview("x", "y");
        item.setFxRate(3029.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
