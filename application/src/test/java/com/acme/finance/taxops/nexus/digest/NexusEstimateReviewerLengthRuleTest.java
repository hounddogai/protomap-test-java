package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusEstimateReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        NexusEstimateReviewerLengthRule rule = new NexusEstimateReviewerLengthRule(1000);
        NexusEstimate item = NexusEstimates.newNexusEstimate("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
