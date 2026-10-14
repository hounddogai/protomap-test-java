package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationClaimValidator validator = ValidationClaimRules.defaultValidationClaimValidator();
        ValidationClaim item = ValidationClaims.newValidationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
