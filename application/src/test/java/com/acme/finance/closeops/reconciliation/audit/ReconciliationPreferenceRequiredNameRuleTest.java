package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ReconciliationPreferenceRequiredNameRule rule = new ReconciliationPreferenceRequiredNameRule("reconciliation preference needs this field");
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
