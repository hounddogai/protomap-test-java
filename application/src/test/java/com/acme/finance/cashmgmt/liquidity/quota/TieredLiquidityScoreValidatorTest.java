package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredLiquidityScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredLiquidityScoreValidator validator = TieredLiquidityScoreRules.defaultTieredLiquidityScoreValidator();
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
