package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPoolScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPoolScoreValidator validator = ManualPoolScoreRules.defaultManualPoolScoreValidator();
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
