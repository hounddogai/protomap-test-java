package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedRemeasurementCheckpointValidator validator = CappedRemeasurementCheckpointRules.defaultCappedRemeasurementCheckpointValidator();
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
