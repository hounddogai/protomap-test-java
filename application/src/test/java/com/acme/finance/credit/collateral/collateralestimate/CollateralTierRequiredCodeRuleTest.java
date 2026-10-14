package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralTierRequiredCodeRule rule = new CollateralTierRequiredCodeRule("collateral tier needs a value");
        CollateralTier item = CollateralTiers.newCollateralTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
