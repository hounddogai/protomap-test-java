package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolManifestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LegacyPoolManifestLimitRangeRule rule = new LegacyPoolManifestLimitRangeRule(80, 120);
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
