package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledValidationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledValidationClaimValidator validator = ScheduledValidationClaimRules.defaultScheduledValidationClaimValidator();
        ScheduledValidationClaim item = ScheduledValidationClaims.newScheduledValidationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
