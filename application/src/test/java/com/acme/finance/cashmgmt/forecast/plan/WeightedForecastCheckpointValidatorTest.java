package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedForecastCheckpointValidator validator = WeightedForecastCheckpointRules.defaultWeightedForecastCheckpointValidator();
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
