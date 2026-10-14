package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionManifestTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        DistributionManifestTenorDaysRangeRule rule = new DistributionManifestTenorDaysRangeRule(64, 120);
        DistributionManifest item = DistributionManifests.newDistributionManifest("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
