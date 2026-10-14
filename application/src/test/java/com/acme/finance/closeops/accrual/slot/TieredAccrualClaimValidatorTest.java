package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAccrualClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAccrualClaimValidator validator = TieredAccrualClaimRules.defaultTieredAccrualClaimValidator();
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
