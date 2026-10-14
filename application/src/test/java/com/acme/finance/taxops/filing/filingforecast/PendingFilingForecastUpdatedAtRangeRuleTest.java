package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingForecastUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingFilingForecastUpdatedAtRangeRule rule = new PendingFilingForecastUpdatedAtRangeRule(3600, 3600);
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
