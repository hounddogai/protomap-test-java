package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioForecastRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScenarioForecastRequiredLabelRule rule = new ScenarioForecastRequiredLabelRule("scenario forecast needs an entry");
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
