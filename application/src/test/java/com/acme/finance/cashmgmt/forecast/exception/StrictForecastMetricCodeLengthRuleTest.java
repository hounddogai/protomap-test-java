package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictForecastMetricCodeLengthRule rule = new StrictForecastMetricCodeLengthRule(80);
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
