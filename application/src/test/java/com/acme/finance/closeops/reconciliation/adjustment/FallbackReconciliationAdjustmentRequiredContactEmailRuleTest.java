package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        FallbackReconciliationAdjustmentRequiredContactEmailRule rule = new FallbackReconciliationAdjustmentRequiredContactEmailRule(
                "fallback reconciliation adjustment needs a value");
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
