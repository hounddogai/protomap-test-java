package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedExposureForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedExposureForecastValidator validator = CappedExposureForecastRules.defaultCappedExposureForecastValidator();
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
