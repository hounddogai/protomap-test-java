package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        FallbackTaxLotForecastMinimumRangeRule rule = new FallbackTaxLotForecastMinimumRangeRule(1.5, 2094.0);
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("x", "y");
        item.setMinimum(2095.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
