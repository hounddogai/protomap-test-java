package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityScheduleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LiquidityScheduleVersionRangeRule rule = new LiquidityScheduleVersionRangeRule(16, 80);
        LiquiditySchedule item = LiquiditySchedules.newLiquiditySchedule("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
