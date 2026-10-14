package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RegionalSpendLimitManifestRatioRangeRule rule = new RegionalSpendLimitManifestRatioRangeRule(7.4, 1847.3);
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("x", "y");
        item.setRatio(1848.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
