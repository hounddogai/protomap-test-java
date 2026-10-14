package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseForecastSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PeriodCloseForecastSequenceRangeRule rule = new PeriodCloseForecastSequenceRangeRule(16, 1000);
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
