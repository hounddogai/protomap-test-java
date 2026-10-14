package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PerformanceObligationAgreementOwnerIdLengthRule rule = new PerformanceObligationAgreementOwnerIdLengthRule(1000);
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
