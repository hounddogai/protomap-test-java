package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledLiquidityProfileRequiredNameRule rule = new ScheduledLiquidityProfileRequiredNameRule("scheduled liquidity profile needs this field");
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
