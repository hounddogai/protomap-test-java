package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictForecastMetricTitleLengthRule rule = new StrictForecastMetricTitleLengthRule(64);
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
