package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAgreementSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ProvisionAgreementSummaryLengthRule rule = new ProvisionAgreementSummaryLengthRule(32);
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("x", "y");
        item.setSummary("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
