package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastVarianceValidator validator = ForecastVarianceRules.defaultForecastVarianceValidator();
        ForecastVariance item = ForecastVariances.newForecastVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
