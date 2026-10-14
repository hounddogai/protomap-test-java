package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduledLiquidityProfileNameLengthRule rule = new ScheduledLiquidityProfileNameLengthRule(80);
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
