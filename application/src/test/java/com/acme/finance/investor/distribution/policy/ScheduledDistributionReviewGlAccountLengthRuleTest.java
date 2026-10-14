package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ScheduledDistributionReviewGlAccountLengthRule rule = new ScheduledDistributionReviewGlAccountLengthRule(64);
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
