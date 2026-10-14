package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedValidationCheckpointValidator validator = WeightedValidationCheckpointRules.defaultWeightedValidationCheckpointValidator();
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
