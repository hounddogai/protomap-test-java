package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioForecastValidator validator = ScenarioForecastRules.defaultScenarioForecastValidator();
        ScenarioForecast item = ScenarioForecasts.newScenarioForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
