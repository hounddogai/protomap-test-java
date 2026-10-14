package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalSpendLimitManifestFloorValueRangeRule rule = new RegionalSpendLimitManifestFloorValueRangeRule(1.4, 2015.9);
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("x", "y");
        item.setFloorValue(2017.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
