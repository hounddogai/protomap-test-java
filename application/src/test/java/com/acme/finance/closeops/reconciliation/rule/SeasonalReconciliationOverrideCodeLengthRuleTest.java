package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalReconciliationOverrideCodeLengthRule rule = new SeasonalReconciliationOverrideCodeLengthRule(1000);
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
