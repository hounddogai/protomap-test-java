package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralCycleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CollateralCycleBatchSizeRangeRule rule = new CollateralCycleBatchSizeRangeRule(32, 120);
        CollateralCycle item = CollateralCycles.newCollateralCycle("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
