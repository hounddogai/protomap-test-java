package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        WeightedRemeasurementBaselineRequiredContactEmailRule rule = new WeightedRemeasurementBaselineRequiredContactEmailRule(
                "weighted remeasurement baseline needs an entry");
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
