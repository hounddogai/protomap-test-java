package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityScheduleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LiquidityScheduleNameLengthRule rule = new LiquidityScheduleNameLengthRule(64);
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
