package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        StrictAllocationManifestSummaryLengthRule rule = new StrictAllocationManifestSummaryLengthRule(16);
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
