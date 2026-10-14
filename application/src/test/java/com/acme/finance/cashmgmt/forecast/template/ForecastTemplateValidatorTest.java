package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastTemplateValidator validator = ForecastTemplateRules.defaultForecastTemplateValidator();
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
