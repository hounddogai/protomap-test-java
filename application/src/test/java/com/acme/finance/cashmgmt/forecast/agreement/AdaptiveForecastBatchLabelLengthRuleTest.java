package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveForecastBatchLabelLengthRule rule = new AdaptiveForecastBatchLabelLengthRule(86400);
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
