package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralVarianceThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CollateralVarianceThresholdRangeRule rule = new CollateralVarianceThresholdRangeRule(5.0, 198.4);
        CollateralVariance item = CollateralVariances.newCollateralVariance("x", "y");
        item.setThreshold(199.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
