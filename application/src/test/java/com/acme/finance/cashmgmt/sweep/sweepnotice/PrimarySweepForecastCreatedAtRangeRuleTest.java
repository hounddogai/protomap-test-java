package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PrimarySweepForecastCreatedAtRangeRule rule = new PrimarySweepForecastCreatedAtRangeRule(32, 80);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
