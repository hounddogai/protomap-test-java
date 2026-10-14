package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingReceiptBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingReceiptBatchRequiredCodeRule rule = new PendingReceiptBatchRequiredCodeRule("pending receipt batch needs an entry");
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
