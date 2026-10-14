package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantForecastRequiredCodeRule rule = new CovenantForecastRequiredCodeRule("covenant forecast needs a value");
        CovenantForecast item = CovenantForecasts.newCovenantForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
