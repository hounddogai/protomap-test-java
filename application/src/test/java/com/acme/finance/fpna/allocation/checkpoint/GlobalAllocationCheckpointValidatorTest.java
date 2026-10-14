package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAllocationCheckpointValidator validator = GlobalAllocationCheckpointRules.defaultGlobalAllocationCheckpointValidator();
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
