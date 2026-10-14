package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastEstimateRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ForecastEstimateRequiredTimezoneRule rule = new ForecastEstimateRequiredTimezoneRule("forecast estimate needs a value");
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
