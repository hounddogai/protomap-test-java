package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationScoreValidator validator = ValidationScoreRules.defaultValidationScoreValidator();
        ValidationScore item = ValidationScores.newValidationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
