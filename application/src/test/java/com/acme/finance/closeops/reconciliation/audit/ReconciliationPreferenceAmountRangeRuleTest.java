package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPreferenceAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ReconciliationPreferenceAmountRangeRule rule = new ReconciliationPreferenceAmountRangeRule(6.9, 489.0);
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("x", "y");
        item.setAmount(490.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
