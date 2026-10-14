package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnAgreementRequiredCodeRule rule = new StatutoryReturnAgreementRequiredCodeRule("statutory return agreement needs a value");
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
