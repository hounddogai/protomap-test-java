package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingBatchInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        WithholdingBatchInvoiceRefLengthRule rule = new WithholdingBatchInvoiceRefLengthRule(80);
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("x", "y");
        item.setInvoiceRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
