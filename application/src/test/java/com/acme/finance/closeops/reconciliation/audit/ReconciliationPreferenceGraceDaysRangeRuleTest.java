package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ReconciliationPreferenceGraceDaysRangeRule rule = new ReconciliationPreferenceGraceDaysRangeRule(32, 120);
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
