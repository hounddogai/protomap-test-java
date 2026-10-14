package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastSegmentCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        WeightedForecastSegmentCeilingRangeRule rule = new WeightedForecastSegmentCeilingRangeRule(8.4, 4991.6);
        WeightedForecastSegment item = WeightedForecastSegments.newWeightedForecastSegment("x", "y");
        item.setCeiling(4993.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
