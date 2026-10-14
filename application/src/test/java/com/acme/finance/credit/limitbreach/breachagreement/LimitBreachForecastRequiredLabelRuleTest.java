package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LimitBreachForecastRequiredLabelRule rule = new LimitBreachForecastRequiredLabelRule("limit breach forecast needs an entry");
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
