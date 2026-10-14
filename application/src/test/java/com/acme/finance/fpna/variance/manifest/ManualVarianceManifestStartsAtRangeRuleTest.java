package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVarianceManifestStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ManualVarianceManifestStartsAtRangeRule rule = new ManualVarianceManifestStartsAtRangeRule(32, 1000);
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
