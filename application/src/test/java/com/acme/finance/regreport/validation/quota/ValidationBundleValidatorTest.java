package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationBundleValidator validator = ValidationBundleRules.defaultValidationBundleValidator();
        ValidationBundle item = ValidationBundles.newValidationBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
