package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        WeightedTaxReturnForecastTaxRateRangeRule rule = new WeightedTaxReturnForecastTaxRateRangeRule(6.0, 430.1);
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("x", "y");
        item.setTaxRate(431.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
