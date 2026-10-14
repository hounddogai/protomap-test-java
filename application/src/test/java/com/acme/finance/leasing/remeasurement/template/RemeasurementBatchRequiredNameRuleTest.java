package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RemeasurementBatchRequiredNameRule rule = new RemeasurementBatchRequiredNameRule("remeasurement batch needs this field");
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
