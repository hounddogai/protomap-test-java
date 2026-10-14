package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultPolicyBreachForecastRequiredCodeRule rule = new DefaultPolicyBreachForecastRequiredCodeRule("default policy breach forecast needs this field");
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
