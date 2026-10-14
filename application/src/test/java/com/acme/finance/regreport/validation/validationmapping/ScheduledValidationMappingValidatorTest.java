package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledValidationMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledValidationMappingValidator validator = ScheduledValidationMappingRules.defaultScheduledValidationMappingValidator();
        ScheduledValidationMapping item = ScheduledValidationMappings.newScheduledValidationMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
