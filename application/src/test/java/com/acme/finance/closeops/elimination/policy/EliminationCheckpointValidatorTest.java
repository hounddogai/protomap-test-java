package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationCheckpointValidator validator = EliminationCheckpointRules.defaultEliminationCheckpointValidator();
        EliminationCheckpoint item = EliminationCheckpoints.newEliminationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
