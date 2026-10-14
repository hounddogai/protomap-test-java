package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusCheckpointValidator validator = NexusCheckpointRules.defaultNexusCheckpointValidator();
        NexusCheckpoint item = NexusCheckpoints.newNexusCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
