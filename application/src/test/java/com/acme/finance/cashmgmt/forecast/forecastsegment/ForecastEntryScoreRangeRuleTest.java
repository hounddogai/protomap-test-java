package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEntryScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ForecastEntryScoreRangeRule rule = new ForecastEntryScoreRangeRule(0.3, 3104.6);
        ForecastEntry item = ForecastEntries.newForecastEntry("x", "y");
        item.setScore(3106.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
