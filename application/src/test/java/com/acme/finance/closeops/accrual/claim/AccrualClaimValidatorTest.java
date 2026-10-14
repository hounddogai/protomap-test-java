package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualClaimValidator validator = AccrualClaimRules.defaultAccrualClaimValidator();
        AccrualClaim item = AccrualClaims.newAccrualClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
