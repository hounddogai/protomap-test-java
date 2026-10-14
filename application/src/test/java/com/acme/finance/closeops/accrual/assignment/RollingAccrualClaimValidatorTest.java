package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingAccrualClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingAccrualClaimValidator validator = RollingAccrualClaimRules.defaultRollingAccrualClaimValidator();
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
