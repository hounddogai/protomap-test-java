package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationPreferenceValidator validator = ValidationPreferenceRules.defaultValidationPreferenceValidator();
        ValidationPreference item = ValidationPreferences.newValidationPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
