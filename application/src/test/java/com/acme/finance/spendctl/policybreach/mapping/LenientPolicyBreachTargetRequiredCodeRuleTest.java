package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientPolicyBreachTargetRequiredCodeRule rule = new LenientPolicyBreachTargetRequiredCodeRule("lenient policy breach target needs a value");
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
