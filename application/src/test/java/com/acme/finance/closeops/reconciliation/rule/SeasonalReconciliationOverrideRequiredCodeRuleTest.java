package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalReconciliationOverrideRequiredCodeRule rule = new SeasonalReconciliationOverrideRequiredCodeRule("seasonal reconciliation override needs this field");
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
