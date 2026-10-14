package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientStatutoryReturnAgreementCodeLengthRule rule = new LenientStatutoryReturnAgreementCodeLengthRule(64);
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
