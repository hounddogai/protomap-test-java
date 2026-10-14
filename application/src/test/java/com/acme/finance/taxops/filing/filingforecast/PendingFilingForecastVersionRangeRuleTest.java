package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingForecastVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PendingFilingForecastVersionRangeRule rule = new PendingFilingForecastVersionRangeRule(120, 255);
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("x", "y");
        item.setVersion(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
