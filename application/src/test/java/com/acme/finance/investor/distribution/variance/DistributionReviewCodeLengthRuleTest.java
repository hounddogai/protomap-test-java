package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DistributionReviewCodeLengthRule rule = new DistributionReviewCodeLengthRule(16);
        DistributionReview item = DistributionReviews.newDistributionReview("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
