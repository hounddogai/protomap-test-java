package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackPlanVersionPolicyLabelLengthRule rule = new FallbackPlanVersionPolicyLabelLengthRule(32);
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
