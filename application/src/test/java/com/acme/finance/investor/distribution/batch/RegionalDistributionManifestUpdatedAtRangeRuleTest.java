package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RegionalDistributionManifestUpdatedAtRangeRule rule = new RegionalDistributionManifestUpdatedAtRangeRule(80, 86400);
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
