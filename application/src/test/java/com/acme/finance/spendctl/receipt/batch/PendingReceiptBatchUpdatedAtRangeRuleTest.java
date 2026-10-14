package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingReceiptBatchUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingReceiptBatchUpdatedAtRangeRule rule = new PendingReceiptBatchUpdatedAtRangeRule(32, 1000);
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
