package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseForecastMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PeriodCloseForecastMaximumRangeRule rule = new PeriodCloseForecastMaximumRangeRule(1.7, 2400.9);
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("x", "y");
        item.setMaximum(2402.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
