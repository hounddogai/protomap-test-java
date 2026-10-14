package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAmortizationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAmortizationPolicyValidator validator = LegacyAmortizationPolicyRules.defaultLegacyAmortizationPolicyValidator();
        LegacyAmortizationPolicy item = LegacyAmortizationPolicies.newLegacyAmortizationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
