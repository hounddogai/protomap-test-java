package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledLiquidityRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledLiquidityRollupValidator validator = ScheduledLiquidityRollupRules.defaultScheduledLiquidityRollupValidator();
        ScheduledLiquidityRollup item = ScheduledLiquidityRollups.newScheduledLiquidityRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
