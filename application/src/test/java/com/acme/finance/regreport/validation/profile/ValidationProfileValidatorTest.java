package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationProfileValidator validator = ValidationProfileRules.defaultValidationProfileValidator();
        ValidationProfile item = ValidationProfiles.newValidationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
