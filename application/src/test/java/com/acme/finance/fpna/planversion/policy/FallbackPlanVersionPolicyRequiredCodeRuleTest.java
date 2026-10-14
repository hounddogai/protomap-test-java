package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackPlanVersionPolicyRequiredCodeRule rule = new FallbackPlanVersionPolicyRequiredCodeRule("fallback plan version policy needs this field");
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
