package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralAgreementCodeLengthRule rule = new DeferralAgreementCodeLengthRule(64);
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
