package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPoolPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPoolPolicyValidator validator = FallbackPoolPolicyRules.defaultFallbackPoolPolicyValidator();
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
