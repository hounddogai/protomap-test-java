package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackTaxLotForecastRequiredTitleRule rule = new FallbackTaxLotForecastRequiredTitleRule("fallback tax lot forecast needs this field");
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
