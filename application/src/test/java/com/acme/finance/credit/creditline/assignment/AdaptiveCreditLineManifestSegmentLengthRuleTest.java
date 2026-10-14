package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineManifestSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        AdaptiveCreditLineManifestSegmentLengthRule rule = new AdaptiveCreditLineManifestSegmentLengthRule(80);
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
