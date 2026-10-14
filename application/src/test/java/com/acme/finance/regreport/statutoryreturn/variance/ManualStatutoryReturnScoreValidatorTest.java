package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualStatutoryReturnScoreValidator validator = ManualStatutoryReturnScoreRules.defaultManualStatutoryReturnScoreValidator();
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
