package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFundBatchInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        LenientFundBatchInvoiceRefLengthRule rule = new LenientFundBatchInvoiceRefLengthRule(80);
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("x", "y");
        item.setInvoiceRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
