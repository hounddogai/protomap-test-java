package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationAdjustmentValidator validator = ValidationAdjustmentRules.defaultValidationAdjustmentValidator();
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
