package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveForecastAdjustmentRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AdaptiveForecastAdjustmentRequiredSummaryRule rule = new AdaptiveForecastAdjustmentRequiredSummaryRule("adaptive forecast adjustment needs a value");
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
