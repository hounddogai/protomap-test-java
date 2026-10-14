package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RemeasurementMappingLabelLengthRule rule = new RemeasurementMappingLabelLengthRule(32);
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
