package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingReceiptBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingReceiptBatchCodeLengthRule rule = new PendingReceiptBatchCodeLengthRule(3600);
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
