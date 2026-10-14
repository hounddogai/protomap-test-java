package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReconciliationPreferenceNameLengthRule rule = new ReconciliationPreferenceNameLengthRule(16);
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
