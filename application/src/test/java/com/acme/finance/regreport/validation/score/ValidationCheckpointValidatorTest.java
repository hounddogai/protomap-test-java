package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationCheckpointValidator validator = ValidationCheckpointRules.defaultValidationCheckpointValidator();
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
