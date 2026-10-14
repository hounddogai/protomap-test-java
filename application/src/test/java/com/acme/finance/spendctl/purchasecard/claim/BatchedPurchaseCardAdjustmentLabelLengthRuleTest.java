package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedPurchaseCardAdjustmentLabelLengthRule rule = new BatchedPurchaseCardAdjustmentLabelLengthRule(86400);
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
