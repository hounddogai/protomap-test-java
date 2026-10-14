package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveForecastRuleBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AdaptiveForecastRuleBudgetRangeRule rule = new AdaptiveForecastRuleBudgetRangeRule(9.2, 2406.8);
        AdaptiveForecastRule item = AdaptiveForecastRules.newAdaptiveForecastRule("x", "y");
        item.setBudget(2408.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
