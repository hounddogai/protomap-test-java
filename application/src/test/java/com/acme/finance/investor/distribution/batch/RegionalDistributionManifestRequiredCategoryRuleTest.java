package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalDistributionManifestRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RegionalDistributionManifestRequiredCategoryRule rule = new RegionalDistributionManifestRequiredCategoryRule("regional distribution manifest needs a value");
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
