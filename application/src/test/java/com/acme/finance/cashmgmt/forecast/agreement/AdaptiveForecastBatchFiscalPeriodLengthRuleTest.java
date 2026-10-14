package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AdaptiveForecastBatchFiscalPeriodLengthRule rule = new AdaptiveForecastBatchFiscalPeriodLengthRule(80);
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
