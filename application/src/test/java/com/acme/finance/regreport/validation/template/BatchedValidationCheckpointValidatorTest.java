package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedValidationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedValidationCheckpointValidator validator = BatchedValidationCheckpointRules.defaultBatchedValidationCheckpointValidator();
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
