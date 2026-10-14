package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        NexusReviewNameLengthRule rule = new NexusReviewNameLengthRule(255);
        NexusReview item = NexusReviews.newNexusReview("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
