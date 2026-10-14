package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPerformanceObligationAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientPerformanceObligationAgreementCodeLengthRule rule = new LenientPerformanceObligationAgreementCodeLengthRule(16);
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
