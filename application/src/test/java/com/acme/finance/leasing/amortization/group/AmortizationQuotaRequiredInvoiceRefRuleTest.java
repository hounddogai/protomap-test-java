package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationQuotaRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AmortizationQuotaRequiredInvoiceRefRule rule = new AmortizationQuotaRequiredInvoiceRefRule("amortization quota needs an entry");
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
