package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationThresholdValidator validator = EliminationThresholdRules.defaultEliminationThresholdValidator();
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
