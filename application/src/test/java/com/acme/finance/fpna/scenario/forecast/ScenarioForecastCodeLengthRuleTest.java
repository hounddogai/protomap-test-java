package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioForecastCodeLengthRule rule = new ScenarioForecastCodeLengthRule(1000);
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
