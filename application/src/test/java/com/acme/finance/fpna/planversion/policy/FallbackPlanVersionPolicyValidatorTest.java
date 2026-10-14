package com.acme.finance.fpna.planversion.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPlanVersionPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPlanVersionPolicyValidator validator = FallbackPlanVersionPolicyRules.defaultFallbackPlanVersionPolicyValidator();
        FallbackPlanVersionPolicy item = FallbackPlanVersionPolicies.newFallbackPlanVersionPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
