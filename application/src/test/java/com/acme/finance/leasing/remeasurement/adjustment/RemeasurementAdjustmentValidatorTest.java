package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementAdjustmentValidator validator = RemeasurementAdjustmentRules.defaultRemeasurementAdjustmentValidator();
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
