package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        RegionalSpendLimitManifestRateRangeRule rule = new RegionalSpendLimitManifestRateRangeRule(2.1, 1540.8);
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("x", "y");
        item.setRate(1542.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
