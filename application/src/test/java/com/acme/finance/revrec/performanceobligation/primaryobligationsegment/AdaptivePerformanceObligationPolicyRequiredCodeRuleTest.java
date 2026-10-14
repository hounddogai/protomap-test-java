package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptivePerformanceObligationPolicyRequiredCodeRule rule = new AdaptivePerformanceObligationPolicyRequiredCodeRule(
                "adaptive performance obligation policy needs this field");
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
