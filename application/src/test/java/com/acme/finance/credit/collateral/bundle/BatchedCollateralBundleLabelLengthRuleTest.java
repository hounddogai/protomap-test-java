package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedCollateralBundleLabelLengthRule rule = new BatchedCollateralBundleLabelLengthRule(255);
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
