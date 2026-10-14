package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationQuotaInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        AmortizationQuotaInvoiceRefLengthRule rule = new AmortizationQuotaInvoiceRefLengthRule(1000);
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("x", "y");
        item.setInvoiceRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
