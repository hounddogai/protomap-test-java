package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        BatchedCollateralBaselineBudgetRangeRule rule = new BatchedCollateralBaselineBudgetRangeRule(5.2, 1906.4);
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("x", "y");
        item.setBudget(1907.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
