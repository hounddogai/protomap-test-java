package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastEstimateCodeLengthRule rule = new ForecastEstimateCodeLengthRule(16);
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
