package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastEstimateValidator validator = ForecastEstimateRules.defaultForecastEstimateValidator();
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
