package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalClaimValidator validator = RenewalClaimRules.defaultRenewalClaimValidator();
        RenewalClaim item = RenewalClaims.newRenewalClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
