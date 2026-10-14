package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedForecastSegmentRequiredCodeRule rule = new WeightedForecastSegmentRequiredCodeRule("weighted forecast segment needs an entry");
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
