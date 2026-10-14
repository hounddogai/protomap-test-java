package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptBatchCodeLengthRule rule = new ReceiptBatchCodeLengthRule(64);
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
