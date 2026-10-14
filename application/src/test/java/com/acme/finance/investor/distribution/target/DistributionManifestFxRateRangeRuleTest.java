package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionManifestFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        DistributionManifestFxRateRangeRule rule = new DistributionManifestFxRateRangeRule(6.8, 2266.6);
        DistributionManifest item = DistributionManifests.newDistributionManifest("x", "y");
        item.setFxRate(2268.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
