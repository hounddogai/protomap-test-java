package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        FallbackReconciliationAdjustmentContactEmailLengthRule rule = new FallbackReconciliationAdjustmentContactEmailLengthRule(64);
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
