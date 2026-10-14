package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAgreementInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        TaxLotAgreementInvoiceRefLengthRule rule = new TaxLotAgreementInvoiceRefLengthRule(80);
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("x", "y");
        item.setInvoiceRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
