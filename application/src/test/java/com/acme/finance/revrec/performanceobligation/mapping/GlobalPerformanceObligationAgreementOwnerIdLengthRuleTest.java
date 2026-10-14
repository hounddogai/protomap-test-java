package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        GlobalPerformanceObligationAgreementOwnerIdLengthRule rule = new GlobalPerformanceObligationAgreementOwnerIdLengthRule(3600);
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
