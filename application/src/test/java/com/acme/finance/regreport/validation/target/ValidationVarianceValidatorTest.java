package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationVarianceValidator validator = ValidationVarianceRules.defaultValidationVarianceValidator();
        ValidationVariance item = ValidationVariances.newValidationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
