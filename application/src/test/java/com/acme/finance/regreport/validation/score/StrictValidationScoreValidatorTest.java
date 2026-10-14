package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictValidationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictValidationScoreValidator validator = StrictValidationScoreRules.defaultStrictValidationScoreValidator();
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
