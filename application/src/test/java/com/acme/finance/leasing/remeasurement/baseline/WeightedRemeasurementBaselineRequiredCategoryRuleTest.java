package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        WeightedRemeasurementBaselineRequiredCategoryRule rule = new WeightedRemeasurementBaselineRequiredCategoryRule("weighted remeasurement baseline needs a value");
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
