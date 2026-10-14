package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAdjustmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        BatchedPurchaseCardAdjustmentChecksumLengthRule rule = new BatchedPurchaseCardAdjustmentChecksumLengthRule(86400);
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
