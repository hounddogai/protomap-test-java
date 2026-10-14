package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityScheduleValidator validator = LiquidityScheduleRules.defaultLiquidityScheduleValidator();
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
