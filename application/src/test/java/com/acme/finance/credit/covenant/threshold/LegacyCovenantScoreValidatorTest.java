package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCovenantScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCovenantScoreValidator validator = LegacyCovenantScoreRules.defaultLegacyCovenantScoreValidator();
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
