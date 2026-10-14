package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralTierTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CollateralTierTitleLengthRule rule = new CollateralTierTitleLengthRule(80);
        CollateralTier item = CollateralTiers.newCollateralTier("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
