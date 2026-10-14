package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFundBatchRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        LenientFundBatchRequiredInvoiceRefRule rule = new LenientFundBatchRequiredInvoiceRefRule("lenient fund batch needs an entry");
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
