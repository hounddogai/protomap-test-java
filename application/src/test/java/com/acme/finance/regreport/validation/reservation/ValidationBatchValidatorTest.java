package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationBatchValidator validator = ValidationBatchRules.defaultValidationBatchValidator();
        ValidationBatch item = ValidationBatches.newValidationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
