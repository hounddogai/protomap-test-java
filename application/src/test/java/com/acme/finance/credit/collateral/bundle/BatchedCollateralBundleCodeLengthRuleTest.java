package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedCollateralBundleCodeLengthRule rule = new BatchedCollateralBundleCodeLengthRule(255);
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
