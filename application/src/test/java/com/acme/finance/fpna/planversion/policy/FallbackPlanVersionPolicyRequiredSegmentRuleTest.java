package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        FallbackPlanVersionPolicyRequiredSegmentRule rule = new FallbackPlanVersionPolicyRequiredSegmentRule("fallback plan version policy needs this field");
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
