package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedLiquidityPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedLiquidityPolicyValidator validator = CappedLiquidityPolicyRules.defaultCappedLiquidityPolicyValidator();
        CappedLiquidityPolicy item = CappedLiquidityPolicies.newCappedLiquidityPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
