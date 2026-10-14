package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusEstimateVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        NexusEstimateVersionRangeRule rule = new NexusEstimateVersionRangeRule(32, 255);
        NexusEstimate item = NexusEstimates.newNexusEstimate("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
