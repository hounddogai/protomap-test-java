package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLiquidityScheduleRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ManualLiquidityScheduleRequiredTimezoneRule rule = new ManualLiquidityScheduleRequiredTimezoneRule("manual liquidity schedule needs this field");
        ManualLiquiditySchedule item = ManualLiquiditySchedules.newManualLiquiditySchedule("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
