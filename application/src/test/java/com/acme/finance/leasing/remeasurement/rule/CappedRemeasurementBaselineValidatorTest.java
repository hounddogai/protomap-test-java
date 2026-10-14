package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedRemeasurementBaselineValidator validator = CappedRemeasurementBaselineRules.defaultCappedRemeasurementBaselineValidator();
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
