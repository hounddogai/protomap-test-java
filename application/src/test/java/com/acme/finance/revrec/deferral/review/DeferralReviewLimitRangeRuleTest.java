package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralReviewLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DeferralReviewLimitRangeRule rule = new DeferralReviewLimitRangeRule(1000, 1000);
        DeferralReview item = DeferralReviews.newDeferralReview("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
