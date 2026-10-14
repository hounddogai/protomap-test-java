package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReconciliationAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackReconciliationAdjustmentCodeLengthRule rule = new FallbackReconciliationAdjustmentCodeLengthRule(64);
        FallbackReconciliationAdjustment item = FallbackReconciliationAdjustments.newFallbackReconciliationAdjustment("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
