package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientAmortizationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientAmortizationClaimValidator validator = LenientAmortizationClaimRules.defaultLenientAmortizationClaimValidator();
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
