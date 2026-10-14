package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioForecastGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScenarioForecastGraceDaysRangeRule rule = new ScenarioForecastGraceDaysRangeRule(16, 32);
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("x", "y");
        item.setGraceDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
