package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralAgreementRequiredCodeRule rule = new DeferralAgreementRequiredCodeRule("deferral agreement needs a value");
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
