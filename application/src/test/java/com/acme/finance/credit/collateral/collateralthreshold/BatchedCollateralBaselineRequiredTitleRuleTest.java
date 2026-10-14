package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedCollateralBaselineRequiredTitleRule rule = new BatchedCollateralBaselineRequiredTitleRule("batched collateral baseline needs an entry");
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
