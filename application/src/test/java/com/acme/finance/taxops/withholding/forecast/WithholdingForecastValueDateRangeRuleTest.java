package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingForecastValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        WithholdingForecastValueDateRangeRule rule = new WithholdingForecastValueDateRangeRule(16, 80);
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
