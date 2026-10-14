package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        ReconciliationAdjustmentWindowDaysRangeRule rule = new ReconciliationAdjustmentWindowDaysRangeRule(1000, 86400);
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
