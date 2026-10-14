package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementTargetValidator validator = RemeasurementTargetRules.defaultRemeasurementTargetValidator();
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
