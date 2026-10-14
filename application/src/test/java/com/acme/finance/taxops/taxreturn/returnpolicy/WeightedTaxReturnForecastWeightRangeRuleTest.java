package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        WeightedTaxReturnForecastWeightRangeRule rule = new WeightedTaxReturnForecastWeightRangeRule(4.5, 3857.4);
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("x", "y");
        item.setWeight(3858.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
