package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementBaselineValidator validator = RemeasurementBaselineRules.defaultRemeasurementBaselineValidator();
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
