package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PerformanceObligationAgreementCodeLengthRule rule = new PerformanceObligationAgreementCodeLengthRule(120);
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
