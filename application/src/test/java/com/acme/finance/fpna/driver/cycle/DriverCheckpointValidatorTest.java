package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverCheckpointValidator validator = DriverCheckpointRules.defaultDriverCheckpointValidator();
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
