package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StrictDistributionReviewVersionRangeRule rule = new StrictDistributionReviewVersionRangeRule(16, 86400);
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
