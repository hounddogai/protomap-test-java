package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicySegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        FallbackPlanVersionPolicySegmentLengthRule rule = new FallbackPlanVersionPolicySegmentLengthRule(255);
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
