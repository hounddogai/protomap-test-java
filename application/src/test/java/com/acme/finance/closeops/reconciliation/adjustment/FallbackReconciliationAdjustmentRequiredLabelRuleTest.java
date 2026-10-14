package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackReconciliationAdjustmentRequiredLabelRule rule = new FallbackReconciliationAdjustmentRequiredLabelRule(
                "fallback reconciliation adjustment needs a value");
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
