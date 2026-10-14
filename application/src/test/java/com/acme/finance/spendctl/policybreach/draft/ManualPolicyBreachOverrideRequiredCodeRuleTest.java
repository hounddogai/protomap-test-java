package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualPolicyBreachOverrideRequiredCodeRule rule = new ManualPolicyBreachOverrideRequiredCodeRule("manual policy breach override needs an entry");
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
