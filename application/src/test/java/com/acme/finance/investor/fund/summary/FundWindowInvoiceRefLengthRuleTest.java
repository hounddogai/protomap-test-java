package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundWindowInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        FundWindowInvoiceRefLengthRule rule = new FundWindowInvoiceRefLengthRule(255);
        FundWindow item = FundWindows.newFundWindow("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
