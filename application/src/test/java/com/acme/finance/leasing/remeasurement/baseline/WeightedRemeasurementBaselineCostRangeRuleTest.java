package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        WeightedRemeasurementBaselineCostRangeRule rule = new WeightedRemeasurementBaselineCostRangeRule(1.1, 2695.9);
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("x", "y");
        item.setCost(2697.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
