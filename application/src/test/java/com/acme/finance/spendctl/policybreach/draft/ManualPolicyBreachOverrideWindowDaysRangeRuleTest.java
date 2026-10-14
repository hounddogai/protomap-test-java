package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachOverrideWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ManualPolicyBreachOverrideWindowDaysRangeRule rule = new ManualPolicyBreachOverrideWindowDaysRangeRule(16, 1000);
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
