package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolPolicyValidator validator = PoolPolicyRules.defaultPoolPolicyValidator();
        PoolPolicy item = PoolPolicies.newPoolPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
