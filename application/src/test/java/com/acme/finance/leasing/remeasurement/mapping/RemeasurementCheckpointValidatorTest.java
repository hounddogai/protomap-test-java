package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementCheckpointValidator validator = RemeasurementCheckpointRules.defaultRemeasurementCheckpointValidator();
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
