package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        RegionalVarianceAgreementInvoiceRefLengthRule rule = new RegionalVarianceAgreementInvoiceRefLengthRule(255);
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
