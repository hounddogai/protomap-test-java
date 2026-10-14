package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFilingAgreementInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        TieredFilingAgreementInvoiceRefLengthRule rule = new TieredFilingAgreementInvoiceRefLengthRule(32);
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("x", "y");
        item.setInvoiceRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
