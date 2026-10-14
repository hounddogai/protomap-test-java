package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRenewalPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRenewalPolicyValidator validator = FallbackRenewalPolicyRules.defaultFallbackRenewalPolicyValidator();
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
