package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ManualPolicyBreachOverrideCreatedAtRangeRule rule = new ManualPolicyBreachOverrideCreatedAtRangeRule(80, 80);
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
