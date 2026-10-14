package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralBatchRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CollateralBatchRetriesRangeRule rule = new CollateralBatchRetriesRangeRule(16, 1000);
        CollateralBatch item = CollateralBatches.newCollateralBatch("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
