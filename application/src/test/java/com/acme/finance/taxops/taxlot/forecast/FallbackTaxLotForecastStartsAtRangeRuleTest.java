package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        FallbackTaxLotForecastStartsAtRangeRule rule = new FallbackTaxLotForecastStartsAtRangeRule(64, 120);
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
