package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralBatchCodeLengthRule rule = new CollateralBatchCodeLengthRule(32);
        CollateralBatch item = CollateralBatches.newCollateralBatch("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
