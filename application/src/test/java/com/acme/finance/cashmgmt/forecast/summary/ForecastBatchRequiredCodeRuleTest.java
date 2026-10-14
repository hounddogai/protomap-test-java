package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastBatchRequiredCodeRule rule = new ForecastBatchRequiredCodeRule("forecast batch needs this field");
        ForecastBatch item = ForecastBatches.newForecastBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
