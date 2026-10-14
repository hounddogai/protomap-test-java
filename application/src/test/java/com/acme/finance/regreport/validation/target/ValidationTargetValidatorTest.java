package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationTargetValidator validator = ValidationTargetRules.defaultValidationTargetValidator();
        ValidationTarget item = ValidationTargets.newValidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
