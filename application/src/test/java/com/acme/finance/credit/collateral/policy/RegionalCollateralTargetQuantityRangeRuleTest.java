package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        RegionalCollateralTargetQuantityRangeRule rule = new RegionalCollateralTargetQuantityRangeRule(80, 86400);
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
