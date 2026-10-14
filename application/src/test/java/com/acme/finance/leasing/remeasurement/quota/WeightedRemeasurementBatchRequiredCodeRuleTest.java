package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedRemeasurementBatchRequiredCodeRule rule = new WeightedRemeasurementBatchRequiredCodeRule("weighted remeasurement batch needs a value");
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
