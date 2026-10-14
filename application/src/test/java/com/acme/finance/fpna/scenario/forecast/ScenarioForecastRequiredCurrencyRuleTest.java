package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioForecastRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ScenarioForecastRequiredCurrencyRule rule = new ScenarioForecastRequiredCurrencyRule("scenario forecast needs an entry");
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
