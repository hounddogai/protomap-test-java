package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementBatchRequiredCodeRule rule = new RemeasurementBatchRequiredCodeRule("remeasurement batch needs this field");
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
