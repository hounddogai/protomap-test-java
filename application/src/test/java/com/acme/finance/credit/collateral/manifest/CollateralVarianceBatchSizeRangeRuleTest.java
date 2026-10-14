package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralVarianceBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CollateralVarianceBatchSizeRangeRule rule = new CollateralVarianceBatchSizeRangeRule(16, 120);
        CollateralVariance item = CollateralVariances.newCollateralVariance("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
