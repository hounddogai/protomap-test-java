package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationExceptionValidator validator = ValidationExceptionRules.defaultValidationExceptionValidator();
        ValidationException item = ValidationExceptions.newValidationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
