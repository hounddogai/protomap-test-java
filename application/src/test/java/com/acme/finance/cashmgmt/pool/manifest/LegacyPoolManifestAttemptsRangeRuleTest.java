package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolManifestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        LegacyPoolManifestAttemptsRangeRule rule = new LegacyPoolManifestAttemptsRangeRule(255, 3600);
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
