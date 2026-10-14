package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictTaxLotAgreementTitleLengthRule rule = new StrictTaxLotAgreementTitleLengthRule(64);
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
