package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ScheduledLiquidityProfileRequiredChecksumRule rule = new ScheduledLiquidityProfileRequiredChecksumRule("scheduled liquidity profile needs this field");
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
