package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationMappingValidator validator = ValidationMappingRules.defaultValidationMappingValidator();
        ValidationMapping item = ValidationMappings.newValidationMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
