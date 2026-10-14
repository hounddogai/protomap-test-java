package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementDigestCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        FallbackRemeasurementDigestCeilingRangeRule rule = new FallbackRemeasurementDigestCeilingRangeRule(8.8, 841.2);
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("x", "y");
        item.setCeiling(842.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
