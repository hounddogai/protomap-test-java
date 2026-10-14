package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxLotAgreementLabelLengthRule rule = new TaxLotAgreementLabelLengthRule(64);
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
