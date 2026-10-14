package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementDigestInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FallbackRemeasurementDigestInterestRateRangeRule rule = new FallbackRemeasurementDigestInterestRateRangeRule(8.3, 4250.4);
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("x", "y");
        item.setInterestRate(4251.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
