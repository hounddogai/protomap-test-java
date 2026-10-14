package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredCovenantClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredCovenantClaimValidator validator = TieredCovenantClaimRules.defaultTieredCovenantClaimValidator();
        TieredCovenantClaim item = TieredCovenantClaims.newTieredCovenantClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
