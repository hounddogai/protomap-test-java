package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualForecastDraftLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ManualForecastDraftLimitRangeRule rule = new ManualForecastDraftLimitRangeRule(64, 1000);
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
