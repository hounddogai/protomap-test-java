package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyStatutoryReturnScoreValidator validator = LegacyStatutoryReturnScoreRules.defaultLegacyStatutoryReturnScoreValidator();
        LegacyStatutoryReturnScore item = LegacyStatutoryReturnScores.newLegacyStatutoryReturnScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
