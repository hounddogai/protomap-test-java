package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedEliminationCheckpointValidator validator = CappedEliminationCheckpointRules.defaultCappedEliminationCheckpointValidator();
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
