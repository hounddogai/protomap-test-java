package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        FilingForecastExpiresAtRangeRule rule = new FilingForecastExpiresAtRangeRule(64, 80);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
