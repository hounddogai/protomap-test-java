package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySnapshotRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LiquiditySnapshotRequiredUnitRule rule = new LiquiditySnapshotRequiredUnitRule("liquidity snapshot needs a value");
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
