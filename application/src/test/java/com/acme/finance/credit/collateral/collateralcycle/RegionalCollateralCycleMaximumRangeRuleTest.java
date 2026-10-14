package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCollateralCycleMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RegionalCollateralCycleMaximumRangeRule rule = new RegionalCollateralCycleMaximumRangeRule(7.3, 2035.8);
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("x", "y");
        item.setMaximum(2037.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
