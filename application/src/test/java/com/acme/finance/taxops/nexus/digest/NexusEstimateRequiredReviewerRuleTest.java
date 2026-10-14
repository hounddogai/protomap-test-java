package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusEstimateRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        NexusEstimateRequiredReviewerRule rule = new NexusEstimateRequiredReviewerRule("nexus estimate needs this field");
        NexusEstimate item = NexusEstimates.newNexusEstimate("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
