package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ReconciliationPreferenceGlAccountLengthRule rule = new ReconciliationPreferenceGlAccountLengthRule(64);
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
