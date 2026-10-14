package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientStatutoryReturnAgreementNameLengthRule rule = new LenientStatutoryReturnAgreementNameLengthRule(255);
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
