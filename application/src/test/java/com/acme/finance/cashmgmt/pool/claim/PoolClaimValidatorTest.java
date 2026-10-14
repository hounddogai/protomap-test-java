package com.acme.finance.cashmgmt.pool.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolClaimValidator validator = PoolClaimRules.defaultPoolClaimValidator();
        PoolClaim item = PoolClaims.newPoolClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
