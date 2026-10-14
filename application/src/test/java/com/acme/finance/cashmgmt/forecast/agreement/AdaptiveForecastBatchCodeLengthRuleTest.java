package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveForecastBatchCodeLengthRule rule = new AdaptiveForecastBatchCodeLengthRule(80);
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
