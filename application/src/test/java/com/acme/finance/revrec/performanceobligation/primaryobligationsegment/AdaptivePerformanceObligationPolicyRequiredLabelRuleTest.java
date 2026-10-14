package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptivePerformanceObligationPolicyRequiredLabelRule rule = new AdaptivePerformanceObligationPolicyRequiredLabelRule(
                "adaptive performance obligation policy needs a value");
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
