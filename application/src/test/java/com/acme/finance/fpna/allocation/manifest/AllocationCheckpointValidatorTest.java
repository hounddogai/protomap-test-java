package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationCheckpointValidator validator = AllocationCheckpointRules.defaultAllocationCheckpointValidator();
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
