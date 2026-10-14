package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedRemeasurementBatchRequiredTitleRule rule = new WeightedRemeasurementBatchRequiredTitleRule("weighted remeasurement batch needs this field");
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
