package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ScheduledDistributionReviewPhoneLengthRule rule = new ScheduledDistributionReviewPhoneLengthRule(120);
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
