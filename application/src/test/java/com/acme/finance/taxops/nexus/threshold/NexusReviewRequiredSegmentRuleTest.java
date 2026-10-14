package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReviewRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        NexusReviewRequiredSegmentRule rule = new NexusReviewRequiredSegmentRule("nexus review needs this field");
        NexusReview item = NexusReviews.newNexusReview("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
