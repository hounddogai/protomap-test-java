package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        LenientPolicyBreachTargetAttemptsRangeRule rule = new LenientPolicyBreachTargetAttemptsRangeRule(32, 32);
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("x", "y");
        item.setAttempts(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
