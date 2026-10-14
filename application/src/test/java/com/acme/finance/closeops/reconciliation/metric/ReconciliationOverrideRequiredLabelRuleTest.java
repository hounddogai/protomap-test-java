package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationOverrideRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReconciliationOverrideRequiredLabelRule rule = new ReconciliationOverrideRequiredLabelRule("reconciliation override needs a value");
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
