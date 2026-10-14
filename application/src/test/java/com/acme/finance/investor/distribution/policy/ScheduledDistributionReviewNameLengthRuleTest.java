package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduledDistributionReviewNameLengthRule rule = new ScheduledDistributionReviewNameLengthRule(80);
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
