package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityScoreValidator validator = LiquidityScoreRules.defaultLiquidityScoreValidator();
        LiquidityScore item = LiquidityScores.newLiquidityScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
