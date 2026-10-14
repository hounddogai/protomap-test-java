package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedForecastSegmentLabelLengthRule rule = new WeightedForecastSegmentLabelLengthRule(86400);
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
