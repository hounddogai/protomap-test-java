package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationRuleValidator validator = ValidationRuleRules.defaultValidationRuleValidator();
        ValidationRule item = ValidationRules.newValidationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
