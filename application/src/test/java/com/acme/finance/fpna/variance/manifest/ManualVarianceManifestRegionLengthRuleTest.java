package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVarianceManifestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        ManualVarianceManifestRegionLengthRule rule = new ManualVarianceManifestRegionLengthRule(1000);
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("x", "y");
        item.setRegion("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
