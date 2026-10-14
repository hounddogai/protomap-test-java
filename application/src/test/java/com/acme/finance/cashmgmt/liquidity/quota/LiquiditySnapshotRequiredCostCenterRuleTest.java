package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquiditySnapshotRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LiquiditySnapshotRequiredCostCenterRule rule = new LiquiditySnapshotRequiredCostCenterRule("liquidity snapshot needs this field");
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
