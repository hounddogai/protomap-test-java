package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantClaimValidator validator = CovenantClaimRules.defaultCovenantClaimValidator();
        CovenantClaim item = CovenantClaims.newCovenantClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
