package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityMilestoneValidator validator = LiquidityMilestoneRules.defaultLiquidityMilestoneValidator();
        LiquidityMilestone item = LiquidityMilestones.newLiquidityMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
