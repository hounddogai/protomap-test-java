package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        BatchedCollateralBaselineCeilingRangeRule rule = new BatchedCollateralBaselineCeilingRangeRule(4.5, 2918.1);
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("x", "y");
        item.setCeiling(2919.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
