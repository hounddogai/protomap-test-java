package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationPolicyRequiredCodeRule rule = new PerformanceObligationPolicyRequiredCodeRule("performance obligation policy needs this field");
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
