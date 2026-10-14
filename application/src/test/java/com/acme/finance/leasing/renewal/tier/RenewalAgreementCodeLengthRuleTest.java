package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalAgreementCodeLengthRule rule = new RenewalAgreementCodeLengthRule(86400);
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
