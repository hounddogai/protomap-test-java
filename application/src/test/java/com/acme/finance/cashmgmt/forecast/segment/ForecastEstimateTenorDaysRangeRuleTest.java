package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEstimateTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ForecastEstimateTenorDaysRangeRule rule = new ForecastEstimateTenorDaysRangeRule(16, 120);
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
