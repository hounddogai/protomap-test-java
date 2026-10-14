package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalDistributionManifestTitleLengthRule rule = new RegionalDistributionManifestTitleLengthRule(3600);
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
