package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralTierRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        CollateralTierRequiredRegionRule rule = new CollateralTierRequiredRegionRule("collateral tier needs this field");
        CollateralTier item = CollateralTiers.newCollateralTier("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
