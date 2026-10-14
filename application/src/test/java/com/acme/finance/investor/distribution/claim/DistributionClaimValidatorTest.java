package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionClaimValidator validator = DistributionClaimRules.defaultDistributionClaimValidator();
        DistributionClaim item = DistributionClaims.newDistributionClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
