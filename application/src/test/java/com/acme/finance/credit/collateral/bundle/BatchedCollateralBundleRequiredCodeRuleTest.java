package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedCollateralBundleRequiredCodeRule rule = new BatchedCollateralBundleRequiredCodeRule("batched collateral bundle needs a value");
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
