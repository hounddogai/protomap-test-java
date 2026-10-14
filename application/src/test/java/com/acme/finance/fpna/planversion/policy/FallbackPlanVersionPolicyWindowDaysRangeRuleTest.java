package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        FallbackPlanVersionPolicyWindowDaysRangeRule rule = new FallbackPlanVersionPolicyWindowDaysRangeRule(255, 86400);
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
