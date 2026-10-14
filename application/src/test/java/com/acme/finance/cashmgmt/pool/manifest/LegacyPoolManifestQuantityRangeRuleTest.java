package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyPoolManifestQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        LegacyPoolManifestQuantityRangeRule rule = new LegacyPoolManifestQuantityRangeRule(16, 32);
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("x", "y");
        item.setQuantity(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
