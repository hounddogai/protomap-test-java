package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVarianceManifestInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        FallbackVarianceManifestInterestRateRangeRule rule = new FallbackVarianceManifestInterestRateRangeRule(1.3, 1252.2);
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("x", "y");
        item.setInterestRate(1253.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
