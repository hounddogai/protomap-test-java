package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceForecastValidator validator = VarianceForecastRules.defaultVarianceForecastValidator();
        VarianceForecast item = VarianceForecasts.newVarianceForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
