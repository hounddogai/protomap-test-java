package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquiditySnapshotRequiredCodeRule rule = new LiquiditySnapshotRequiredCodeRule("liquidity snapshot needs a value");
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
