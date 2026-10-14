package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualLiquidityScheduleCodeLengthRule rule = new ManualLiquidityScheduleCodeLengthRule(120);
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
