package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionReviewLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictDistributionReviewLabelLengthRule rule = new StrictDistributionReviewLabelLengthRule(1000);
        StrictDistributionReview item = StrictDistributionReviews.newStrictDistributionReview("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
