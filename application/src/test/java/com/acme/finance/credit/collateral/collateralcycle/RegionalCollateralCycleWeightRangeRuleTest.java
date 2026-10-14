package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralCycleWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RegionalCollateralCycleWeightRangeRule rule = new RegionalCollateralCycleWeightRangeRule(2.5, 3623.6);
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("x", "y");
        item.setWeight(3625.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
