package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        RemeasurementAdjustmentCurrencyLengthRule rule = new RemeasurementAdjustmentCurrencyLengthRule(120);
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
