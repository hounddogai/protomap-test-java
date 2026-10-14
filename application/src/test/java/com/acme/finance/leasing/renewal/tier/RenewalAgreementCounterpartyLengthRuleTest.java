package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalAgreementCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        RenewalAgreementCounterpartyLengthRule rule = new RenewalAgreementCounterpartyLengthRule(80);
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
