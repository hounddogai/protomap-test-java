package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalReconciliationOverrideLabelLengthRule rule = new SeasonalReconciliationOverrideLabelLengthRule(1000);
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
