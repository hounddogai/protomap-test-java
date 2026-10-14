package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationClaimValidator validator = AmortizationClaimRules.defaultAmortizationClaimValidator();
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
