package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FilingForecastAttemptsRangeRule rule = new FilingForecastAttemptsRangeRule(16, 16);
        FilingForecast item = FilingForecasts.newFilingForecast("x", "y");
        item.setAttempts(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
