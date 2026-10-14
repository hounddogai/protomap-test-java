package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingForecastRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PendingFilingForecastRequiredRegionRule rule = new PendingFilingForecastRequiredRegionRule("pending filing forecast needs a value");
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
