package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTaxReturnForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedTaxReturnForecastRequiredLabelRule rule = new WeightedTaxReturnForecastRequiredLabelRule("weighted tax return forecast needs an entry");
        WeightedTaxReturnForecast item = WeightedTaxReturnForecasts.newWeightedTaxReturnForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
