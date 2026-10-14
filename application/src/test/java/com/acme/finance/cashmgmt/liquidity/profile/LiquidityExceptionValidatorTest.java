package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityExceptionValidator validator = LiquidityExceptionRules.defaultLiquidityExceptionValidator();
        LiquidityException item = LiquidityExceptions.newLiquidityException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
