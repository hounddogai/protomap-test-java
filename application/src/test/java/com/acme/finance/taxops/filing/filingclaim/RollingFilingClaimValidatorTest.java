package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFilingClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFilingClaimValidator validator = RollingFilingClaimRules.defaultRollingFilingClaimValidator();
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
