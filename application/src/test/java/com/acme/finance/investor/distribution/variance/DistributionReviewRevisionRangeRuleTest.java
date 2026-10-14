package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionReviewRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        DistributionReviewRevisionRangeRule rule = new DistributionReviewRevisionRangeRule(120, 3600);
        DistributionReview item = DistributionReviews.newDistributionReview("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
