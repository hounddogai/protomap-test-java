package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAmortizationAdjustmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingAmortizationAdjustmentUpdatedAtRangeRule rule = new PendingAmortizationAdjustmentUpdatedAtRangeRule(32, 64);
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
