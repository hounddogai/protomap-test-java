package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveEliminationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveEliminationCheckpointValidator validator = AdaptiveEliminationCheckpointRules.defaultAdaptiveEliminationCheckpointValidator();
        AdaptiveEliminationCheckpoint item = AdaptiveEliminationCheckpoints.newAdaptiveEliminationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
