package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientStatutoryReturnAgreementRequiredNameRule rule = new LenientStatutoryReturnAgreementRequiredNameRule("lenient statutory return agreement needs an entry");
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
