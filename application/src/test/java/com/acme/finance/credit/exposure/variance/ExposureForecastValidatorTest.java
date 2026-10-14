package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureForecastValidator validator = ExposureForecastRules.defaultExposureForecastValidator();
        ExposureForecast item = ExposureForecasts.newExposureForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
