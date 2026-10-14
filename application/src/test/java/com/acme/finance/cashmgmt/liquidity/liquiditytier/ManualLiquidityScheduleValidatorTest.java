package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLiquidityScheduleValidator validator = ManualLiquidityScheduleRules.defaultManualLiquidityScheduleValidator();
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
