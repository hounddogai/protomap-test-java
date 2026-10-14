package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingForecastTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        WithholdingForecastTenorDaysRangeRule rule = new WithholdingForecastTenorDaysRangeRule(16, 64);
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
