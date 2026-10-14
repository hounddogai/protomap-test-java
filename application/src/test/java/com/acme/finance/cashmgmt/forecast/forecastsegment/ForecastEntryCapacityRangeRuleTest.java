package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEntryCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ForecastEntryCapacityRangeRule rule = new ForecastEntryCapacityRangeRule(120, 1000);
        ForecastEntry item = ForecastEntries.newForecastEntry("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
