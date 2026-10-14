package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusReviewCodeLengthRule rule = new NexusReviewCodeLengthRule(86400);
        NexusReview item = NexusReviews.newNexusReview("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
