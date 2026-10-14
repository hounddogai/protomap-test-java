package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ReconciliationAdjustmentTitleLengthRule rule = new ReconciliationAdjustmentTitleLengthRule(3600);
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
