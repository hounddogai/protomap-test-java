package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusReviewCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        NexusReviewCeilingRangeRule rule = new NexusReviewCeilingRangeRule(8.5, 831.5);
        NexusReview item = NexusReviews.newNexusReview("x", "y");
        item.setCeiling(833.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
