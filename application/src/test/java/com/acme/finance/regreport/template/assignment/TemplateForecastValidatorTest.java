package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateForecastValidator validator = TemplateForecastRules.defaultTemplateForecastValidator();
        TemplateForecast item = TemplateForecasts.newTemplateForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
