package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLiquidityEntrySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        RollingLiquidityEntrySequenceRangeRule rule = new RollingLiquidityEntrySequenceRangeRule(80, 86400);
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
