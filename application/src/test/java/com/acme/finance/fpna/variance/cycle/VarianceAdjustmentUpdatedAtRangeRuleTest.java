package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        VarianceAdjustmentUpdatedAtRangeRule rule = new VarianceAdjustmentUpdatedAtRangeRule(3600, 3600);
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
