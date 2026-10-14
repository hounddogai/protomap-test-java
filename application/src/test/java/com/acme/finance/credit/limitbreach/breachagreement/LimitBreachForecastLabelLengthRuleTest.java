package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachForecastLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachForecastLabelLengthRule rule = new LimitBreachForecastLabelLengthRule(255);
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
