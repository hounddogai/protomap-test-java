package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionReviewCodeLengthRule rule = new ProvisionReviewCodeLengthRule(32);
        ProvisionReview item = ProvisionReviews.newProvisionReview("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
