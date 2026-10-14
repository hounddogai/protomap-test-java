package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionAdjustmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        DistributionAdjustmentWeightRangeRule rule = new DistributionAdjustmentWeightRangeRule(6.6, 3529.3);
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("x", "y");
        item.setWeight(3530.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
