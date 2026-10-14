package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingForecastCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        StrictFilingForecastCreatedAtRangeRule rule = new StrictFilingForecastCreatedAtRangeRule(16, 64);
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
