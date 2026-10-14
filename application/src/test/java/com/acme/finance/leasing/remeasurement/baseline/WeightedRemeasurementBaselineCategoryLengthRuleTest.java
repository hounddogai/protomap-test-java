package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        WeightedRemeasurementBaselineCategoryLengthRule rule = new WeightedRemeasurementBaselineCategoryLengthRule(32);
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("x", "y");
        item.setCategory("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
