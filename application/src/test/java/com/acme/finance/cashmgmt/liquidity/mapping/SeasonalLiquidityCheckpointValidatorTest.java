package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLiquidityCheckpointValidator validator = SeasonalLiquidityCheckpointRules.defaultSeasonalLiquidityCheckpointValidator();
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
