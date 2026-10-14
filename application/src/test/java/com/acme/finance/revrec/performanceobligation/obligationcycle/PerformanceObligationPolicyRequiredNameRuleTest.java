package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PerformanceObligationPolicyRequiredNameRule rule = new PerformanceObligationPolicyRequiredNameRule("performance obligation policy needs a value");
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
