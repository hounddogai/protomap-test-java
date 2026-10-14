package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEntryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ForecastEntryLimitRangeRule rule = new ForecastEntryLimitRangeRule(32, 255);
        ForecastEntry item = ForecastEntries.newForecastEntry("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
