package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralProfileMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CollateralProfileMinimumRangeRule rule = new CollateralProfileMinimumRangeRule(0.4, 1047.9);
        CollateralProfile item = CollateralProfiles.newCollateralProfile("x", "y");
        item.setMinimum(1049.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
