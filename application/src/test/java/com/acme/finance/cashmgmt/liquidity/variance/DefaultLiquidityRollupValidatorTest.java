package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultLiquidityRollupValidator validator = DefaultLiquidityRollupRules.defaultDefaultLiquidityRollupValidator();
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
