package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReviewTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ProvisionReviewTitleLengthRule rule = new ProvisionReviewTitleLengthRule(1000);
        ProvisionReview item = ProvisionReviews.newProvisionReview("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
