package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedForecastSegmentCodeLengthRule rule = new WeightedForecastSegmentCodeLengthRule(86400);
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
