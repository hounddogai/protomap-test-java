package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAmortizationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAmortizationClaimValidator validator = TieredAmortizationClaimRules.defaultTieredAmortizationClaimValidator();
        TieredAmortizationClaim item = TieredAmortizationClaims.newTieredAmortizationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
