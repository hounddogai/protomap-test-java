package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceAdjustmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        VarianceAdjustmentWeightRangeRule rule = new VarianceAdjustmentWeightRangeRule(9.8, 4239.1);
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("x", "y");
        item.setWeight(4240.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
