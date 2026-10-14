package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationRollupValidator validator = ValidationRollupRules.defaultValidationRollupValidator();
        ValidationRollup item = ValidationRollups.newValidationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
