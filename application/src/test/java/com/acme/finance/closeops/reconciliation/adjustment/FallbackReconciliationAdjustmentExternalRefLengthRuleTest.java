package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        FallbackReconciliationAdjustmentExternalRefLengthRule rule = new FallbackReconciliationAdjustmentExternalRefLengthRule(80);
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("x", "y");
        item.setExternalRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
