package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementAdjustmentCodeLengthRule rule = new RemeasurementAdjustmentCodeLengthRule(1000);
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
