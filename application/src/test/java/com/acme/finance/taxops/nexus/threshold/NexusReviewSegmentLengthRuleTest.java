package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReviewSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        NexusReviewSegmentLengthRule rule = new NexusReviewSegmentLengthRule(255);
        NexusReview item = NexusReviews.newNexusReview("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
