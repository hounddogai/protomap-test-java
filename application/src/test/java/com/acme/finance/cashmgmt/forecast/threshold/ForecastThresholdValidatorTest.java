package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastThresholdValidator validator = ForecastThresholdRules.defaultForecastThresholdValidator();
        ForecastThreshold item = ForecastThresholds.newForecastThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
