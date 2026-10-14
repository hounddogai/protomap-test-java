package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundWindowRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        FundWindowRequiredInvoiceRefRule rule = new FundWindowRequiredInvoiceRefRule("fund window needs this field");
        FundWindow item = FundWindows.newFundWindow("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
