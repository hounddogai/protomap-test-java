package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioForecastCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScenarioForecastCurrencyLengthRule rule = new ScenarioForecastCurrencyLengthRule(1000);
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
