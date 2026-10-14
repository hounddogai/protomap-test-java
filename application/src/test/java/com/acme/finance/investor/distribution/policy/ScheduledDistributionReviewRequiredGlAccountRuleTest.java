package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        ScheduledDistributionReviewRequiredGlAccountRule rule = new ScheduledDistributionReviewRequiredGlAccountRule("scheduled distribution review needs this field");
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
