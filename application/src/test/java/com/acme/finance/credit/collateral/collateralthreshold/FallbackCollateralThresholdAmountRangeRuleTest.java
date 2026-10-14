package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCollateralThresholdAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        FallbackCollateralThresholdAmountRangeRule rule = new FallbackCollateralThresholdAmountRangeRule(9.5, 623.2);
        FallbackCollateralThreshold item = FallbackCollateralThresholds.newFallbackCollateralThreshold("x", "y");
        item.setAmount(624.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
