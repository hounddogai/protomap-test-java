package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverManifestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        DriverManifestRevisionRangeRule rule = new DriverManifestRevisionRangeRule(255, 3600);
        DriverManifest item = DriverManifests.newDriverManifest("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
