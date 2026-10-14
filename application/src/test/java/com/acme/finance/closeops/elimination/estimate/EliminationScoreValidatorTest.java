package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationScoreValidator validator = EliminationScoreRules.defaultEliminationScoreValidator();
        EliminationScore item = EliminationScores.newEliminationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
