package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryPolicyBreachOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryPolicyBreachOverrideRequiredCodeRule rule = new PrimaryPolicyBreachOverrideRequiredCodeRule("primary policy breach override needs an entry");
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
