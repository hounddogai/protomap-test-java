package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        AdaptivePerformanceObligationPolicyRegionLengthRule rule = new AdaptivePerformanceObligationPolicyRegionLengthRule(80);
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
