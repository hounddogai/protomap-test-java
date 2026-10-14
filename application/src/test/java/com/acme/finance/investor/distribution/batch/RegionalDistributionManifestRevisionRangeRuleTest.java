package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RegionalDistributionManifestRevisionRangeRule rule = new RegionalDistributionManifestRevisionRangeRule(3600, 3600);
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
