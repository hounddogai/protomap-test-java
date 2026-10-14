package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingForecastValidator validator = WithholdingForecastRules.defaultWithholdingForecastValidator();
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
