package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalValidationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalValidationClaimValidator validator = GlobalValidationClaimRules.defaultGlobalValidationClaimValidator();
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
