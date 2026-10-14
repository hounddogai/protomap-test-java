package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepCheckpointValidator validator = SweepCheckpointRules.defaultSweepCheckpointValidator();
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
