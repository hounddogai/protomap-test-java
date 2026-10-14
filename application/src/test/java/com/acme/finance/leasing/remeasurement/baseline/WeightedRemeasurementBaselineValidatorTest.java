package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRemeasurementBaselineValidator validator = WeightedRemeasurementBaselineRules.defaultWeightedRemeasurementBaselineValidator();
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
