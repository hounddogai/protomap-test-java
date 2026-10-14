package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptivePerformanceObligationPolicyLabelLengthRule rule = new AdaptivePerformanceObligationPolicyLabelLengthRule(1000);
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
