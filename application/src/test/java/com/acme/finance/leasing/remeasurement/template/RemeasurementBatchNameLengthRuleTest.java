package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RemeasurementBatchNameLengthRule rule = new RemeasurementBatchNameLengthRule(120);
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
