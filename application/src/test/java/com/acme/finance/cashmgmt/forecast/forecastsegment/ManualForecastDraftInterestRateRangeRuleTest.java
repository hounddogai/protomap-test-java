package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualForecastDraftInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ManualForecastDraftInterestRateRangeRule rule = new ManualForecastDraftInterestRateRangeRule(8.5, 1224.5);
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("x", "y");
        item.setInterestRate(1226.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
