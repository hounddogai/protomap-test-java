package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultPolicyBreachForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DefaultPolicyBreachForecastNameLengthRule rule = new DefaultPolicyBreachForecastNameLengthRule(255);
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
