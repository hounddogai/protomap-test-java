package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AdaptiveAmortizationAdjustmentUpdatedAtRangeRule rule = new AdaptiveAmortizationAdjustmentUpdatedAtRangeRule(32, 64);
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
