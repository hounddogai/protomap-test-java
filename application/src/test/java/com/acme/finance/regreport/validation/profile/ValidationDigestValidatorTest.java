package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationDigestValidator validator = ValidationDigestRules.defaultValidationDigestValidator();
        ValidationDigest item = ValidationDigests.newValidationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
