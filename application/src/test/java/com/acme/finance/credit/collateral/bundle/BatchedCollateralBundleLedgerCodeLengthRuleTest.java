package com.acme.finance.credit.collateral.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralBundleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        BatchedCollateralBundleLedgerCodeLengthRule rule = new BatchedCollateralBundleLedgerCodeLengthRule(32);
        BatchedCollateralBundle item = BatchedCollateralBundles.newBatchedCollateralBundle("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
