package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionReviewRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DistributionReviewRequiredTitleRule rule = new DistributionReviewRequiredTitleRule("distribution review needs a value");
        DistributionReview item = DistributionReviews.newDistributionReview("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
