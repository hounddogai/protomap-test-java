package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StatutoryReturnAgreementTitleLengthRule rule = new StatutoryReturnAgreementTitleLengthRule(16);
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
