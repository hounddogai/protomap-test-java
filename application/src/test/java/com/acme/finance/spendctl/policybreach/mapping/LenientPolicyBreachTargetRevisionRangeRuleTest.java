package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientPolicyBreachTargetRevisionRangeRule rule = new LenientPolicyBreachTargetRevisionRangeRule(16, 64);
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("x", "y");
        item.setRevision(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
