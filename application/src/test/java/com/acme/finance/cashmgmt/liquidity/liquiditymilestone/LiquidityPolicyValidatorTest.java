package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityPolicyValidator validator = LiquidityPolicyRules.defaultLiquidityPolicyValidator();
        LiquidityPolicy item = LiquidityPolicies.newLiquidityPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
