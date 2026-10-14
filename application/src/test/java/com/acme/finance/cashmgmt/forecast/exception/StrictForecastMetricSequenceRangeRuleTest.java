package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastMetricSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        StrictForecastMetricSequenceRangeRule rule = new StrictForecastMetricSequenceRangeRule(16, 120);
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
