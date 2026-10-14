package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualPolicyBreachOverrideRequiredLabelRule rule = new ManualPolicyBreachOverrideRequiredLabelRule("manual policy breach override needs an entry");
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
