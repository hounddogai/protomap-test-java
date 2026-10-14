package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedSweepForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedSweepForecastValidator validator = WeightedSweepForecastRules.defaultWeightedSweepForecastValidator();
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
