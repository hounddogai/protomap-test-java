package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RegionalAllocationAgreementRequiredInvoiceRefRule rule = new RegionalAllocationAgreementRequiredInvoiceRefRule("regional allocation agreement needs an entry");
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
