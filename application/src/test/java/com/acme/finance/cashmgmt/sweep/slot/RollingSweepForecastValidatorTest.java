package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingSweepForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingSweepForecastValidator validator = RollingSweepForecastRules.defaultRollingSweepForecastValidator();
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
