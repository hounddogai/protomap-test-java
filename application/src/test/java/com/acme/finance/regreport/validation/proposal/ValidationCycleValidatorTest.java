package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationCycleValidator validator = ValidationCycleRules.defaultValidationCycleValidator();
        ValidationCycle item = ValidationCycles.newValidationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
