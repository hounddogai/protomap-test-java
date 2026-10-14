package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveForecastBatchNameLengthRule rule = new AdaptiveForecastBatchNameLengthRule(255);
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
