package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedTaxReturnForecastRequiredCodeRule rule = new WeightedTaxReturnForecastRequiredCodeRule("weighted tax return forecast needs this field");
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
