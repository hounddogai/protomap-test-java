package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FilingForecastDurationMinutesRangeRule rule = new FilingForecastDurationMinutesRangeRule(16, 64);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setDurationMinutes(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
