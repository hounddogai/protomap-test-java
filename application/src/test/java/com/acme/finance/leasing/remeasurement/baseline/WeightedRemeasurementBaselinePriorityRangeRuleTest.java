package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselinePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        WeightedRemeasurementBaselinePriorityRangeRule rule = new WeightedRemeasurementBaselinePriorityRangeRule(32, 86400);
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
