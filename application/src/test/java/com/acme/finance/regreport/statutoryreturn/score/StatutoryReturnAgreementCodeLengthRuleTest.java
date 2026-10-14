package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnAgreementCodeLengthRule rule = new StatutoryReturnAgreementCodeLengthRule(86400);
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
