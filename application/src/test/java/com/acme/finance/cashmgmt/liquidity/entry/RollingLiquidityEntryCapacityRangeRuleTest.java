package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLiquidityEntryCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RollingLiquidityEntryCapacityRangeRule rule = new RollingLiquidityEntryCapacityRangeRule(64, 255);
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
