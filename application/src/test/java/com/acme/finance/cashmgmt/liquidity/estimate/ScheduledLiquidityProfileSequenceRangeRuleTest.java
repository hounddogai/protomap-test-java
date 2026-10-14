package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ScheduledLiquidityProfileSequenceRangeRule rule = new ScheduledLiquidityProfileSequenceRangeRule(64, 80);
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
