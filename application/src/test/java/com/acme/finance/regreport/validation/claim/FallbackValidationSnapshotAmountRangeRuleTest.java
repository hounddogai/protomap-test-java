package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        FallbackValidationSnapshotAmountRangeRule rule = new FallbackValidationSnapshotAmountRangeRule(8.7, 4282.6);
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("x", "y");
        item.setAmount(4284.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
