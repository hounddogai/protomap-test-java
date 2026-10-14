package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReconciliationPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientReconciliationPreferenceNameLengthRule rule = new LenientReconciliationPreferenceNameLengthRule(64);
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
