package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        TieredCollateralTargetGraceDaysRangeRule rule = new TieredCollateralTargetGraceDaysRangeRule(32, 64);
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("x", "y");
        item.setGraceDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
