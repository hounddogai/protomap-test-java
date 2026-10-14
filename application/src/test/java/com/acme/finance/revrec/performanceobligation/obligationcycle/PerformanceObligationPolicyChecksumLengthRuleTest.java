package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        PerformanceObligationPolicyChecksumLengthRule rule = new PerformanceObligationPolicyChecksumLengthRule(1000);
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
