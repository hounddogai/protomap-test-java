package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackVarianceManifestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        FallbackVarianceManifestUpdatedAtRangeRule rule = new FallbackVarianceManifestUpdatedAtRangeRule(64, 120);
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
