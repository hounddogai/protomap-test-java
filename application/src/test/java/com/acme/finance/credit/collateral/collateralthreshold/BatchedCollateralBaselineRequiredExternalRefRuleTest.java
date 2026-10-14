package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        BatchedCollateralBaselineRequiredExternalRefRule rule = new BatchedCollateralBaselineRequiredExternalRefRule("batched collateral baseline needs this field");
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
