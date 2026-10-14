package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ReconciliationAdjustmentCurrencyLengthRule rule = new ReconciliationAdjustmentCurrencyLengthRule(80);
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
