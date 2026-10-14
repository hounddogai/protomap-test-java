package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientReconciliationPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientReconciliationPreferenceRequiredNameRule rule = new LenientReconciliationPreferenceRequiredNameRule("lenient reconciliation preference needs a value");
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
