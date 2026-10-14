package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        StrictTaxLotAgreementGlAccountLengthRule rule = new StrictTaxLotAgreementGlAccountLengthRule(3600);
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
