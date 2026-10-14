package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBaselineExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        BatchedCollateralBaselineExternalRefLengthRule rule = new BatchedCollateralBaselineExternalRefLengthRule(1000);
        BatchedCollateralBaseline item = BatchedCollateralBaselines.newBatchedCollateralBaseline("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
