package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CappedAmortizationSummaryInvoiceRefLengthRule rule = new CappedAmortizationSummaryInvoiceRefLengthRule(3600);
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("x", "y");
        item.setInvoiceRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
