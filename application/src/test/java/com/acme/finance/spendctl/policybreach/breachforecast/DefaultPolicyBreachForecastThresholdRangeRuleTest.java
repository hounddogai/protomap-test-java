package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        DefaultPolicyBreachForecastThresholdRangeRule rule = new DefaultPolicyBreachForecastThresholdRangeRule(4.6, 589.8);
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("x", "y");
        item.setThreshold(591.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
