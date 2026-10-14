package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleForecastFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        AdaptiveScheduleForecastFloorValueRangeRule rule = new AdaptiveScheduleForecastFloorValueRangeRule(2.2, 603.4);
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("x", "y");
        item.setFloorValue(604.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
